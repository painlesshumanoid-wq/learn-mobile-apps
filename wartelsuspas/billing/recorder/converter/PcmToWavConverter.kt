package com.wartelsuspas.billing.recorder.converter

import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream

object PcmToWavConverter {

    private const val SAMPLE_RATE = 44100
    private const val CHANNELS = 1
    private const val BITS_PER_SAMPLE = 16

    fun convert(

        pcmFile: File,

        wavFile: File

    ) {

        val pcmSize = pcmFile.length().toInt()

        FileInputStream(pcmFile).use { input ->

            FileOutputStream(wavFile).use { output ->

                writeHeader(

                    output,

                    pcmSize

                )

                val buffer = ByteArray(4096)

                while (true) {

                    val read = input.read(buffer)

                    if (read == -1)
                        break

                    output.write(

                        buffer,

                        0,

                        read

                    )

                }

            }

        }

    }

    private fun writeHeader(

        out: FileOutputStream,

        pcmSize: Int

    ) {

        val totalDataLen = pcmSize + 36

        val byteRate =
            SAMPLE_RATE *
                    CHANNELS *
                    BITS_PER_SAMPLE / 8

        val header = ByteArray(44)

        header[0] = 'R'.code.toByte()
        header[1] = 'I'.code.toByte()
        header[2] = 'F'.code.toByte()
        header[3] = 'F'.code.toByte()

        writeInt(header,4,totalDataLen)

        header[8]='W'.code.toByte()
        header[9]='A'.code.toByte()
        header[10]='V'.code.toByte()
        header[11]='E'.code.toByte()

        header[12]='f'.code.toByte()
        header[13]='m'.code.toByte()
        header[14]='t'.code.toByte()
        header[15]=' '.code.toByte()

        writeInt(header,16,16)

        writeShort(header,20,1)

        writeShort(header,22,CHANNELS)

        writeInt(header,24,SAMPLE_RATE)

        writeInt(header,28,byteRate)

        writeShort(
            header,
            32,
            CHANNELS * BITS_PER_SAMPLE / 8
        )

        writeShort(
            header,
            34,
            BITS_PER_SAMPLE
        )

        header[36]='d'.code.toByte()
        header[37]='a'.code.toByte()
        header[38]='t'.code.toByte()
        header[39]='a'.code.toByte()

        writeInt(header,40,pcmSize)

        out.write(header)

    }

    private fun writeInt(

        data:ByteArray,

        offset:Int,

        value:Int

    ){

        data[offset]=(value and 0xff).toByte()

        data[offset+1]=((value shr 8) and 0xff).toByte()

        data[offset+2]=((value shr 16) and 0xff).toByte()

        data[offset+3]=((value shr 24) and 0xff).toByte()

    }

    private fun writeShort(

        data:ByteArray,

        offset:Int,

        value:Int

    ){

        data[offset]=(value and 0xff).toByte()

        data[offset+1]=((value shr 8) and 0xff).toByte()

    }

}