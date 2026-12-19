package pl.droidsonroids.relinker.elf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class i implements Closeable {
    private final int a;
    private final FileChannel b;

    public i(File r2) throws FileNotFoundException {
        this.a = 1179403647;
        if (r2 == null) goto L9;
        if (r2.exists() == false) goto L9;
        this.b = new FileInputStream(r2).getChannel();
        return;
    L9:
        throw new IllegalArgumentException("File is null or does not exist");
    }

    private long a(d r11, long r12, long r14) throws IOException {
        long r0 = 0;
    L4:
        if (r0 >= r12) goto L15;
        e r2 = r11.b(r0);
        if (r2.a != 1) goto L13;
        long r3 = r2.c;
        if (r3 > r14) goto L13;
        if (r14 > (r2.d + r3)) goto L13;
        return (r14 - r3) + r2.b;
    L13:
        r0 = r0 + 1;
        goto L4
    L15:
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    public d b() throws IOException {
        this.b.position(0);
        ByteBuffer r0 = ByteBuffer.allocate(8);
        r0.order(ByteOrder.LITTLE_ENDIAN);
        if (j(r0, 0) != 1179403647) goto L17;
        short r1 = e(r0, 4);
        if (e(r0, 5) != 2) goto L7;
        boolean r2 = true;
    L8:
        if (r1 == 1) goto L10;
        if (r1 != 2) goto L15;
        return new h(r2, this);
    L15:
        throw new IllegalStateException("Invalid class type!");
    L10:
        return new g(r2, this);
    L7:
        r2 = false;
        goto L8
    L17:
        throw new IllegalArgumentException("Invalid ELF Magic!");
    }

    public List<String> c() throws IOException {
        this.b.position(0);
        ArrayList r7 = new ArrayList();
        d r3 = b();
        ByteBuffer r8 = ByteBuffer.allocate(8);
        if (r3.a == false) goto L5;
        ByteOrder r0 = ByteOrder.BIG_ENDIAN;
    L6:
        r8.order(r0);
        long r4 = r3.f;
        int r1 = 0;
        if (r4 != 65535) goto L9;
        r4 = r3.c(0).a;
    L9:
        long r9 = 0;
    L11:
        if (r9 >= r4) goto L16;
        e r13 = r3.b(r9);
        if (r13.a == 2) goto L14;
        r9 = r9 + 1;
        goto L11
    L14:
        long r10 = r13.b;
    L18:
        if (r10 == 0) goto L20;
        ArrayList r14 = new ArrayList();
        long r15 = 0;
    L22:
        c r2 = r3.a(r10, r1);
        long r18 = r10;
        long r11 = r2.a;
        if (r11 != 1) goto L26;
        r14.add(Long.valueOf(r2.b));
    L28:
        r1 = r1 + 1;
        if (r2.a == 0) goto L31;
        r10 = r18;
        goto L22
    L31:
        if (r15 == 0) goto L38;
        long r5 = a(r3, r4, r15);
        Iterator r6 = r14.iterator();
    L34:
        if (r6.hasNext() == false) goto L36;
        r7.add(i(r8, ((Long) r6.next()).longValue() + r5));
        goto L34
    L36:
        return r7;
    L38:
        throw new IllegalStateException("String table offset not found!");
    L26:
        if (r11 != 5) goto L28;
        r15 = r2.b;
        goto L28
    L20:
        return Collections.unmodifiableList(r7);
    L16:
        r10 = 0;
        goto L18
    L5:
        r0 = ByteOrder.LITTLE_ENDIAN;
        goto L6
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    protected void d(ByteBuffer r7, long r8, int r10) throws IOException {
        r7.position(0);
        r7.limit(r10);
        long r1 = 0;
    L4:
        if (r1 >= r10) goto L10;
        int r3 = this.b.read(r7, r8 + r1);
        if (r3 == (-1)) goto L9;
        r1 = r1 + ((long) r3);
        goto L4
    L9:
        throw new EOFException();
    L10:
        r7.position(0);
    }

    protected short e(ByteBuffer r2, long r3) throws IOException {
        d(r2, r3, 1);
        return (short) (r2.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    protected int g(ByteBuffer r2, long r3) throws IOException {
        d(r2, r3, 2);
        return r2.getShort() & 65535;
    }

    protected long h(ByteBuffer r2, long r3) throws IOException {
        d(r2, r3, 8);
        return r2.getLong();
    }

    protected String i(ByteBuffer r4, long r5) throws IOException {
        StringBuilder r0 = new StringBuilder();
    L3:
        long r1 = 1 + r5;
        short r6 = e(r4, r5);
        if (r6 == 0) goto L7;
        r0.append((char) r6);
        r5 = r1;
        goto L3
    L7:
        return r0.toString();
    }

    protected long j(ByteBuffer r3, long r4) throws IOException {
        d(r3, r4, 4);
        return ((long) r3.getInt()) & 4294967295L;
    }
}
