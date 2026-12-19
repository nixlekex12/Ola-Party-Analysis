package org.cocos2dx.lib.js;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import okio.Segment;
import org.cocos2dx.lib.Log;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes12.dex */
public class CoCos2dxAACDecoder {
    private static final byte[] EMPTY_DATA = null;
    private static Map<String, DecodeTask> runningTasks;

    public static final class DecodeTask {
        private final int gameLauncherID;
        private final String hashKey;

        public DecodeTask(int r1, String r2) {
            this.gameLauncherID = r1;
            this.hashKey = r2;
        }

        private byte[] decodeAAC(MediaExtractor r13, MediaCodec r14) {
            ByteArrayOutputStream r0 = new ByteArrayOutputStream(1048576);
            MediaCodec.BufferInfo r1 = new MediaCodec.BufferInfo();
        L3:
            int r5 = r14.dequeueInputBuffer(0);
            if (r5 < 0) goto L11;
            ByteBuffer r4 = r14.getInputBuffer(r5);
            if (r4 == null) goto L11;
            int r7 = r13.readSampleData(r4, 0);
            if (r7 >= 0) goto L10;
            r14.queueInputBuffer(r5, 0, 0, 0, 4);
            goto L11
        L10:
            r14.queueInputBuffer(r5, 0, r7, r13.getSampleTime(), 0);
            r13.advance();
        L11:
            int r2 = r14.dequeueOutputBuffer(r1, 0);
            if (r2 == (-3)) goto L23;
            if (r2 != (-2)) goto L16;
            MediaFormat r3 = r14.getOutputFormat();
            Log.d("CoCos2dxAACDecoder", String.format(Locale.ENGLISH, "Decode AAC New format, hashKey = %s, format = %s", new Object[]{this.hashKey, r3}));
            goto L23
        L16:
            if (r2 == (-1)) goto L23;
            ByteBuffer r6 = r14.getOutputBuffer(r2);
            if (r6 == null) goto L23;
            int r8 = r1.size;
            byte[] r9 = new byte[r8];
            r6.get(r9);
            r6.clear();
            r0.write(r9, 0, r8);
            r14.releaseOutputBuffer(r2, false);
        L23:
            if ((r1.flags & 4) == 0) goto L3;
            r0.flush();     // Catch: IOException -> L26
        L28:
            Locale r15 = Locale.ENGLISH;
            Log.d("CoCos2dxAACDecoder", String.format(r15, "OutputBuffer BUFFER_FLAG_END_OF_STREAM, hashKey = %s", new Object[]{this.hashKey}));
            Log.d("CoCos2dxAACDecoder", String.format(r15, "Decode AAC succeed, hashKey = %s", new Object[]{this.hashKey}));
            byte[] r16 = r0.toByteArray();
            r0.close();     // Catch: IOException -> L31
        L33:
            return r16;
        L31:
            e = move-exception;
            e.printStackTrace();
        L26:
            e = move-exception;
            e.printStackTrace();
            goto L28
        }

        private MediaFormat makeAACCodecSpecificData(int r8, int r9, int r10) {
            MediaFormat r0 = new MediaFormat();
            r0.setString("mime", "audio/mp4a-latm");
            r0.setInteger("sample-rate", r9);
            r0.setInteger("channel-count", r10);
            int[] r2 = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, JosStatusCodes.RTN_CODE_COMMON_ERROR};
            int r4 = 0;
            int r5 = -1;
        L3:
            if (r4 >= 12) goto L8;
            if (r2[r4] != r9) goto L7;
            r5 = r4;
        L7:
            r4 = r4 + 1;
            goto L3
        L8:
            if (r5 != (-1)) goto L11;
            return null;
        L11:
            ByteBuffer r11 = ByteBuffer.allocate(2);
            r11.put((byte) ((r8 << 3) | (r5 >> 1)));
            r11.position(1);
            r11.put((byte) (((byte) ((r5 << 7) & TJ.FLAG_FORCESSE3)) | (r10 << 3)));
            r11.flip();
            r0.setByteBuffer("csd-0", r11);
            return r0;
        }

        public byte[] decode(File r9, int[] r10) {
            MediaExtractor r1 = new MediaExtractor();
            r1.setDataSource(r9.getAbsolutePath());     // Catch: Throwable -> L49 Exception -> L51 IOException -> L53
            int r11 = 0;
        L6:
            if (r11 >= r1.getTrackCount()) goto L11;
            MediaFormat r4 = r1.getTrackFormat(r11);     // Catch: Throwable -> L49 Exception -> L51
            if (r4.getString("mime").startsWith("audio/") == true) goto L9;
            r11 = r11 + 1;     // Catch: Throwable -> L49 Exception -> L51
            goto L6
        L9:
            r1.selectTrack(r11);     // Catch: Throwable -> L49 Exception -> L51
            r10[0] = r4.getInteger("sample-rate");     // Catch: Throwable -> L49 Exception -> L51
            r10[1] = r4.getInteger("channel-count");     // Catch: Throwable -> L49 Exception -> L51
            boolean r12 = true;
        L12:
            if (r12 == true) goto L19;
            Locale r13 = Locale.ENGLISH;     // Catch: Throwable -> L49 Exception -> L51
            Log.e("CoCos2dxAACDecoder", String.format(r13, "Decode task not found audio, hashKey = %s", new Object[]{this.hashKey}));     // Catch: Throwable -> L49 Exception -> L51
            byte[] r14 = CoCos2dxAACDecoder.access$000();     // Catch: Throwable -> L49 Exception -> L51
            r1.release();
            return r14;
        L19:
            MediaFormat r15 = makeAACCodecSpecificData(2, r10[0], r10[1]);     // Catch: Throwable -> L49 Exception -> L51
            if (r15 != null) goto L26;
            Locale r16 = Locale.ENGLISH;     // Catch: Throwable -> L49 Exception -> L51
            Log.e("CoCos2dxAACDecoder", String.format(r16, "Decode task makeAACCodecSpecificData failed, hashKey = %s", new Object[]{this.hashKey}));     // Catch: Throwable -> L49 Exception -> L51
            byte[] r17 = CoCos2dxAACDecoder.access$000();     // Catch: Throwable -> L49 Exception -> L51
            r1.release();
            return r17;
        L26:
            MediaCodec r18 = null;
            MediaCodec r5 = MediaCodec.createDecoderByType("audio/mp4a-latm");     // Catch: Throwable -> L36 IOException -> L38
            r5.configure(r15, null, null, 0);     // Catch: Throwable -> L32 IOException -> L34
            r5.start();     // Catch: Throwable -> L32 IOException -> L34
            byte[] r19 = decodeAAC(r1, r5);     // Catch: Throwable -> L32 IOException -> L34
            r5.release();     // Catch: Throwable -> L49 Exception -> L51
            r1.release();
            return r19;
        L34:
            e = e;
            r18 = r5;
        L39:
            Locale r6 = Locale.ENGLISH;     // Catch: Throwable -> L36
            Log.e("CoCos2dxAACDecoder", String.format(r6, "Decode task createDecoderByType error, hashKey = %s", new Object[]{this.hashKey}), e);     // Catch: Throwable -> L36
            byte[] r20 = CoCos2dxAACDecoder.access$000();     // Catch: Throwable -> L36
            if (r18 == null) goto L44;
            r18.release();     // Catch: Throwable -> L49 Exception -> L51
        L44:
            r1.release();
            return r20;
        L32:
            th = th;
            r18 = r5;
        L46:
            if (r18 == null) goto L48;
            r18.release();     // Catch: Throwable -> L49 Exception -> L51
        L48:
            throw th;     // Catch: Throwable -> L49 Exception -> L51
        L38:
            e = e;
        L36:
            th = th;
            goto L46
        L11:
            r12 = false;
        L53:
            e = move-exception;
            Locale r110 = Locale.ENGLISH;     // Catch: Throwable -> L49 Exception -> L51
            Log.e("CoCos2dxAACDecoder", String.format(r110, "Decode task setDataSource error, hashKey = %s", new Object[]{this.hashKey}), e);     // Catch: Throwable -> L49 Exception -> L51
            byte[] r21 = CoCos2dxAACDecoder.access$000();     // Catch: Throwable -> L49 Exception -> L51
            r1.release();
            return r21;
        L51:
            e = move-exception;
            Locale r111 = Locale.ENGLISH;     // Catch: Throwable -> L49
            Log.e("CoCos2dxAACDecoder", String.format(r111, "Decode task error, hashKey = %s", new Object[]{this.hashKey}), e);     // Catch: Throwable -> L49
            r1.release();
            return CoCos2dxAACDecoder.access$000();
        L49:
            th = move-exception;
            r1.release();
            throw th;
        }
    }

    static {
        runningTasks = new HashMap();
        EMPTY_DATA = new byte[0];
    }

    public CoCos2dxAACDecoder() {
    }

    public static /* synthetic */ byte[] access$000() {
        return EMPTY_DATA;
    }

    public static byte[] decodeAACToPCM(int r10, byte[] r11, int[] r12) {
        if (r11 != null) goto L4;
    L36:
        Log.w("CoCos2dxAACDecoder", "Start decodeAACToPCM but aacData is empty");
        return r11;
    L4:
        if (r11.length <= 0) goto L36;
        String r0 = generateHashKey(r11);
        Locale r1 = Locale.ENGLISH;
        Log.d("CoCos2dxAACDecoder", String.format(r1, "Start decodeAACToPCM gameLauncherID = %d, hashKey = %s", new Object[]{Integer.valueOf(r10), r0}));
        String r3 = Cocos2dxHelper.getCocos2dxHelperData(r10).mGameCacheDir;
        File r6 = generatePcmResultFile(r3, r0);
        if (r6.exists() == false) goto L17;
        byte[] r7 = readFromFile(r6);
        if (r7 == null) goto L17;
        if (r7.length <= 0) goto L17;
        ByteBuffer r8 = ByteBuffer.wrap(r7);
        r12[0] = r8.getInt();
        r12[1] = r8.getInt();
        int r9 = r8.capacity() - 8;
        byte[] r13 = new byte[r9];
        r8.get(r13);
        if (r9 <= 0) goto L17;
        Log.d("CoCos2dxAACDecoder", String.format(r1, "Has PCM result cache, gameLauncherID = %d, hashKey = %s, pcmData.length = %d", new Object[]{Integer.valueOf(r10), r0, Integer.valueOf(r9)}));
        return r13;
    L17:
        monitor-enter(CoCos2dxAACDecoder.class);
    L33:
        th = move-exception;
        throw th;
    L19:
        if (runningTasks.get(r0) != null) goto L21;
        DecodeTask r14 = new DecodeTask(r10, r0);     // Catch: Throwable -> L33
        runningTasks.put(r0, r14);     // Catch: Throwable -> L33
        monitor-exit(CoCos2dxAACDecoder.class);     // Catch: Throwable -> L33
        File r15 = generateAacTempFile(r3, r0);
        writeToFile(r11, r15);
        byte[] r16 = r14.decode(r15, r12);
        if (r16 != null) goto L29;
    L31:
        r15.delete();
        return r16;
    L29:
        if (r16.length <= 0) goto L31;
        File r4 = generatePcmResultTempFile(r3, r0);
        ByteBuffer r17 = ByteBuffer.allocate(r16.length + 8);
        r17.putInt(r12[0]);
        r17.putInt(r12[1]);
        r17.put(r16);
        writeToFile(r17.array(), r4);
        r4.renameTo(r6);
        Log.d("CoCos2dxAACDecoder", String.format(r1, "Write PCM data to cache, gameLauncherID = %d, hashKey = %s", new Object[]{Integer.valueOf(r10), r0}));
        goto L31
    L21:
        Log.i("CoCos2dxAACDecoder", String.format(r1, "Has decode task, ignored! gameLauncherID = %d, hashKey = %s", new Object[]{Integer.valueOf(r10), r0}));     // Catch: Throwable -> L33
        byte[] r18 = EMPTY_DATA;     // Catch: Throwable -> L33
        monitor-exit(CoCos2dxAACDecoder.class);     // Catch: Throwable -> L33
        return r18;
    }

    private static File generateAacTempFile(String r3, String r4) {
        String r5 = String.format(Locale.ENGLISH, "_aacTmp-%s", new Object[]{r4});
        File r0 = new File(r3, "aacDecode");
        if (r0.exists() == true) goto L6;
        r0.mkdirs();
    L6:
        return new File(r0, r5);
    }

    private static String generateHashKey(byte[] r0) {
        return getMD5(r0);
    }

    private static File generatePcmResultFile(String r3, String r4) {
        String r5 = String.format(Locale.ENGLISH, "_pcmResult-%s", new Object[]{r4});
        File r0 = new File(r3, "aacDecode");
        if (r0.exists() == true) goto L6;
        r0.mkdirs();
    L6:
        return new File(r0, r5);
    }

    private static File generatePcmResultTempFile(String r3, String r4) {
        String r5 = String.format(Locale.ENGLISH, "_pcmTmp-%s", new Object[]{r4});
        File r0 = new File(r3, "aacDecode");
        if (r0.exists() == true) goto L6;
        r0.mkdirs();
    L6:
        return new File(r0, r5);
    }

    private static String getMD5(byte[] r6) {
        StringBuilder r0 = new StringBuilder();
        MessageDigest r1 = null;
        r1 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L5
        r1.update(r6);     // Catch: NoSuchAlgorithmException -> L5
    L7:
        if (r1 == null) goto L12;
        byte[] r7 = r1.digest();
        int r2 = r7.length;
        int r3 = 0;
    L9:
        if (r3 >= r2) goto L12;
        r0.append(String.format("%02X", new Object[]{Byte.valueOf(r7[r3])}));
        r3 = r3 + 1;
    L12:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0061: MOVE (r5 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:43:0x0061 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.ByteArrayOutputStream] */
    private static byte[] readFromFile(File r6) {
        BufferedInputStream r0 = null;
        BufferedInputStream r1 = new BufferedInputStream(new FileInputStream(r6));     // Catch: Throwable -> L26 IOException -> L28
    L72:
        ByteArrayOutputStream r7 = new ByteArrayOutputStream();     // Catch: Throwable -> L22 IOException -> L24
    L59:
        byte[] r2 = new byte[Segment.SIZE];     // Catch: IOException -> L20 Throwable -> L42
    L7:
        int r3 = r1.read(r2);     // Catch: IOException -> L20 Throwable -> L42
        if (r3 <= 0) goto L10;
        r7.write(r2, 0, r3);     // Catch: IOException -> L20 Throwable -> L42
        goto L7
    L10:
        r7.flush();     // Catch: IOException -> L20 Throwable -> L42
        byte[] r4 = r7.toByteArray();     // Catch: IOException -> L20 Throwable -> L42
        r1.close();     // Catch: IOException -> L13
    L65:
        r7.close();     // Catch: IOException -> L17
    L19:
        return r4;
    L17:
        e = move-exception;
        e.printStackTrace();
    L13:
        e = move-exception;
        e.printStackTrace();
    L20:
        IOException e = e;
    L30:
        e.printStackTrace();     // Catch: Throwable -> L42
        if (r1 != null) goto L63;
    L36:
        if (r7 != null) goto L69;
    L41:
        return null;
    L69:
        r7.close();     // Catch: IOException -> L39
    L39:
        e = move-exception;
        e.printStackTrace();
        goto L41
    L63:
        r1.close();     // Catch: IOException -> L34
    L34:
        e = move-exception;
        e.printStackTrace();
    L24:
        e = move-exception;
        e = e;
        r7 = null;
    L22:
        th = th;
        BufferedInputStream r5 = r1;
        File r8 = null;
    L44:
        r0 = r5;
        ?? r9 = r8;
    L45:
        if (r0 != null) goto L67;
    L50:
        if (r9 == 0) goto L75;
        r9.close();     // Catch: IOException -> L53
        throw th;
    L53:
        e = move-exception;
        e.printStackTrace();
        throw th;
    L75:
        throw th;
    L67:
        r0.close();     // Catch: IOException -> L48
    L48:
        e = move-exception;
        e.printStackTrace();
    L42:
        th = move-exception;
        r5 = r1;
        r8 = r6;
        th = th;
    L28:
        e = move-exception;
        e = e;
        r7 = null;
        r1 = null;
    L26:
        th = th;
        r9 = 0;
        goto L45
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0031 -> B:30:0x0034). Please report as a decompilation issue!!! */
    private static void writeToFile(byte[] r3, File r4) {
        ?? r0 = 0;
        BufferedOutputStream r1 = null;
        r0 = 0;
        BufferedOutputStream r2 = new BufferedOutputStream(new FileOutputStream(r4));     // Catch: Throwable -> L14 IOException -> L16
        boolean r5 = r4.exists();     // Catch: Throwable -> L10 IOException -> L12
        if (r5 == true) goto L7;
        r4.createNewFile();     // Catch: Throwable -> L10 IOException -> L12
    L7:
        r2.write(r3);     // Catch: Throwable -> L10 IOException -> L12
        r2.flush();     // Catch: Throwable -> L10 IOException -> L12
        r2.close();     // Catch: IOException -> L21
        r0 = r5;
    L30:
        return;
    L12:
        e = e;
        r1 = r2;
    L17:
        e.printStackTrace();     // Catch: Throwable -> L14
        r0 = r1;
        if (r1 == null) goto L30;
        r1.close();     // Catch: IOException -> L21
        r0 = r1;
    L10:
        th = th;
        r0 = r2;
    L24:
        if (r0 != 0) goto L37;
    L29:
        throw th;
    L37:
        r0.close();     // Catch: IOException -> L27
    L27:
        e = move-exception;
        e.printStackTrace();
    L14:
        th = th;
    L16:
        e = e;
    L21:
        e = move-exception;
        e.printStackTrace();
        r0 = r0;
        goto L30
    }
}
