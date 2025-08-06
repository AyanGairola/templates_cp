import java.util.*;
import java.io.*;

public class Main {

    static class FastReader {
        private final int BUFFER_SIZE = 1 << 16;
        private DataInputStream din;
        private byte[] buffer;
        private int bufferPointer, bytesRead;

        public FastReader() {
            din = new DataInputStream(System.in);
            buffer = new byte[BUFFER_SIZE];
            bufferPointer = bytesRead = 0;
        }

        public FastReader(InputStream inputStream) {
            din = new DataInputStream(inputStream);
            buffer = new byte[BUFFER_SIZE];
            bufferPointer = bytesRead = 0;
        }

        public String nextLine() throws IOException {
            StringBuilder sb = new StringBuilder();
            byte c;
            while ((c = read()) != -1 && c != '\n') {
                if (c != '\r') {
                    sb.append((char) c);
                }
            }
            return sb.toString();
        }

        public String next() throws IOException {
            skipWhitespace();
            StringBuilder sb = new StringBuilder();
            byte c;
            while ((c = read()) != -1 && !Character.isWhitespace(c)) {
                sb.append((char) c);
            }
            return sb.toString();
        }

        public int nextInt() throws IOException {
            int ret = 0;
            byte c = read();
            while (c <= ' ') {
                c = read();
            }
            boolean neg = (c == '-');
            if (neg) {
                c = read();
            }
            do {
                ret = ret * 10 + c - '0';
            } while ((c = read()) >= '0' && c <= '9');
            return neg ? -ret : ret;
        }

        public long nextLong() throws IOException {
            long ret = 0;
            byte c = read();
            while (c <= ' ') {
                c = read();
            }
            boolean neg = (c == '-');
            if (neg) {
                c = read();
            }
            do {
                ret = ret * 10 + c - '0';
            } while ((c = read()) >= '0' && c <= '9');
            return neg ? -ret : ret;
        }
        
        public double nextDouble() throws IOException {
            double ret = 0, div = 1;
            byte c = read();
            while (c <= ' ') {
                c = read();
            }
            boolean neg = (c == '-');
            if (neg) {
                c = read();
            }
            do {
                ret = ret * 10 + c - '0';
            } while ((c = read()) >= '0' && c <= '9');

            if (c == '.') {
                while ((c = read()) >= '0' && c <= '9') {
                    ret += (c - '0') / (div *= 10);
                }
            }
            return neg ? -ret : ret;
        }

        public char nextChar() throws IOException {
            skipWhitespace();
            return (char) read();
        }
        
        private void fillBuffer() throws IOException {
            bytesRead = din.read(buffer, bufferPointer = 0, BUFFER_SIZE);
            if (bytesRead == -1) {
                buffer[0] = -1;
            }
        }

        private byte read() throws IOException {
            if (bufferPointer == bytesRead) {
                fillBuffer();
            }
            return buffer[bufferPointer++];
        }
        
        private void skipWhitespace() throws IOException {
            byte c;
            while ((c = read()) != -1 && Character.isWhitespace(c));
            bufferPointer--; 
        }

        public void close() throws IOException {
            if (din != null) {
                din.close();
            }
        }
    }

    static class FastWriter {
        private final BufferedWriter bw;

        public FastWriter() {
            this.bw = new BufferedWriter(new OutputStreamWriter(System.out));
        }

        public void print(Object object) throws IOException {
            bw.append("" + object);
        }

        public void println(Object object) throws IOException {
            print(object);
            bw.append("\n");
        }

        public void close() throws IOException {
            bw.close();
        }
    }
    public static long[] arr;
    public static long[] sgt;
    public static void main(String[] args) {
        FastReader fr = new FastReader();
        FastWriter out = new FastWriter();

        try {
            int n = fr.nextInt();
            int q = fr.nextInt();
            arr = new long[n];
            sgt = new long[4*n];
            for(int i = 0; i < n; i++){
                arr[i] = fr.nextLong();
            }
            build(0, n-1, 1);
            while (q-- > 0) {
                int l = fr.nextInt() - 1; 
                int r = fr.nextInt() - 1; 
                int res = (int)query(0, n - 1, 1, l, r);
                out.println(res);
            }
            out.close();
        } 
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    private static int leftChild(int index){
        return 2*index;
    }
    private static int rightChild(int index){
        return 2*index + 1;
    }
    private static long combineChildren(int leftChild, int rightChild){
        return sgt[leftChild] ^ sgt[rightChild];
    }
    private static void build(int s, int e, int index){
        if(s == e){
            sgt[index] = arr[s];
            return;
        }
        int mid = s + (e - s) / 2;
        build(s, mid, leftChild(index));
        build(mid+1, e, rightChild(index));
        sgt[index] = combineChildren(leftChild(index), rightChild(index));
    }
    private static void update(int s, int e, int index, int update_index, long update_value){
        if(s == e){
            sgt[index] = update_value;
            return;
        }
        int mid = s + (e - s) / 2;
        if(mid >= update_index){
            update(s, mid, leftChild(index), update_index, update_value);
        }
        else{
            update(mid+1, e, rightChild(index), update_index, update_value);
        }
        sgt[index] = combineChildren(leftChild(index), rightChild(index));
    }
    private static long query(int s, int e, int index, int l, int r){
        if(s > r || e < l){
            return 0L;
        }
        if(s >= l && e <= r){
            return sgt[index];
        }
        int mid = s + (e - s) / 2;
        long leftContri = query(s, mid, leftChild(index), l, r);
        long rightContri = query(mid+1, e, rightChild(index), l, r);
        return leftContri ^ rightContri;
    }
    
}