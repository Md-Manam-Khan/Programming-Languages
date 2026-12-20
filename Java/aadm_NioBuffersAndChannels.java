import java.io.*;
import java.nio.*;
import java.nio.channels.*;
import java.nio.charset.*;
import java.nio.file.*;
public class aadm_NioBuffersAndChannels
{
    public static void main(String[] args)
    {
        ByteBuffer buffer;
        buffer = ByteBuffer.allocate(16);
        showState("After allocate", buffer);
        buffer.put((byte) 10);
        buffer.put((byte) 20);
        buffer.put((byte) 30);
        showState("After 3 puts", buffer);
        buffer.flip();
        showState("After flip", buffer);
        System.out.println("First byte: " + buffer.get());
        System.out.println("Second byte: " + buffer.get());
        showState("After 2 gets", buffer);
        buffer.rewind();
        showState("After rewind", buffer);
        buffer.clear();
        showState("After clear", buffer);
        try
        {
            Path file;
            file = Files.createTempFile("channelDemo", ".txt");
            FileChannel out;
            out = FileChannel.open(file, StandardOpenOption.WRITE);
            ByteBuffer data;
            data = ByteBuffer.wrap("Hello from a channel".getBytes(StandardCharsets.UTF_8));
            int written;
            written = out.write(data);
            out.close();
            System.out.println("Bytes written: " + written);
            FileChannel in;
            in = FileChannel.open(file, StandardOpenOption.READ);
            System.out.println("Channel size: " + in.size());
            ByteBuffer reader;
            reader = ByteBuffer.allocate(8);
            StringBuilder sb;
            sb = new StringBuilder();
            int bytesRead;
            bytesRead = in.read(reader);
            while (bytesRead != -1)
            {
                reader.flip();
                sb.append(StandardCharsets.UTF_8.decode(reader));
                reader.clear();
                bytesRead = in.read(reader);
            }
            in.close();
            System.out.println("Read back: " + sb);
            Files.delete(file);
        }
        catch (IOException e)
        {
            System.out.println("An IO exception occurred");
        }
    }
    static void showState(String label, ByteBuffer b)
    {
        System.out.println(label + " -> position: " + b.position() + ", limit: " + b.limit() + ", capacity: " + b.capacity() + ", remaining: " + b.remaining());
    }
}
