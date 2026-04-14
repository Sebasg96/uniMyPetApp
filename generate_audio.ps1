$rawDir = 'c:\Users\sebas\AndroidStudioProjects\UnimyPet\app\src\main\res\raw'
New-Item -ItemType Directory -Path $rawDir -Force | Out-Null

function Create-WavFile {
    param(
        [string]$Path,
        [int]$Frequency,
        [int]$DurationSec
    )
    
    $sampleRate = 8000
    $numSamples = $sampleRate * $DurationSec
    $bitsPerSample = 16
    $channels = 1
    $byteRate = $sampleRate * $channels * ($bitsPerSample / 8)
    $blockAlign = $channels * ($bitsPerSample / 8)
    $dataSize = $numSamples * $channels * ($bitsPerSample / 8)
    $chunkSize = 36 + $dataSize
    
    $ms = New-Object System.IO.MemoryStream
    $bw = New-Object System.IO.BinaryWriter($ms)
    
    # RIFF header
    $bw.Write([System.Text.Encoding]::ASCII.GetBytes('RIFF'))
    $bw.Write([int32]$chunkSize)
    $bw.Write([System.Text.Encoding]::ASCII.GetBytes('WAVE'))
    
    # fmt subchunk
    $bw.Write([System.Text.Encoding]::ASCII.GetBytes('fmt '))
    $bw.Write([int32]16)
    $bw.Write([int16]1)
    $bw.Write([int16]$channels)
    $bw.Write([int32]$sampleRate)
    $bw.Write([int32]$byteRate)
    $bw.Write([int16]$blockAlign)
    $bw.Write([int16]$bitsPerSample)
    
    # data subchunk
    $bw.Write([System.Text.Encoding]::ASCII.GetBytes('data'))
    $bw.Write([int32]$dataSize)
    
    # Generate sine wave samples
    for ($i = 0; $i -lt $numSamples; $i++) {
        $t = $i / $sampleRate
        $sample = [math]::Sin(2 * [math]::PI * $Frequency * $t) * 12000
        $bw.Write([int16]$sample)
    }
    
    $bw.Flush()
    [System.IO.File]::WriteAllBytes($Path, $ms.ToArray())
    $bw.Close()
    $ms.Close()
    
    Write-Host "Created $(Split-Path $Path -Leaf)"
}

Create-WavFile -Path (Join-Path $rawDir 'cuidado_perros.wav') -Frequency 440 -DurationSec 3
Create-WavFile -Path (Join-Path $rawDir 'cuidado_gatos.wav') -Frequency 523 -DurationSec 3
Create-WavFile -Path (Join-Path $rawDir 'cuidado_aves.wav') -Frequency 659 -DurationSec 3
Create-WavFile -Path (Join-Path $rawDir 'cuidado_peces.wav') -Frequency 392 -DurationSec 3
Create-WavFile -Path (Join-Path $rawDir 'primeros_auxilios.wav') -Frequency 349 -DurationSec 3

Write-Host 'All audio files created successfully!'
