package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C3255Dp;
import com.facebook.ads.redexgen.X.C3256Dq;
import com.facebook.ads.redexgen.X.C3361Hz;
import com.facebook.ads.redexgen.X.IB;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static String[] A0D;
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = null;
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final List<C3256Dq> A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 27 out of bounds for length 20
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public SpliceInsertCommand(long r3, boolean r5, boolean r6, boolean r7, boolean r8, long r9, long r11, List<C3256Dq> r13, boolean r14, long r15, int r17, int r18, int r19) {
        this.A06 = r3;
        this.A0B = r5;
        this.A09 = r6;
        this.A0A = r7;
        this.A0C = r8;
        this.A05 = r9;
        this.A04 = r11;
        this.A07 = Collections.unmodifiableList(r13);
        this.A08 = r14;
        this.A03 = r15;
        this.A02 = r17;
        this.A00 = r18;
        this.A01 = r19;
    }

    static {
        A0D = new String[]{"rwcuqOJ6EdQ67q2Mv0J2HHeiL", "WP4j4wUrwc9dHeO22M7i1JH5Vq97obJg", "mJZdPTUXLZu74", "VLU2rxkJGeQdQarAjhhUo7gMPCvQOQS9", "TorhhvAEpNk7fEbKtUMeNjy7yeYkErzW", "2cgHesvtXq3tKj0PCMbQTWS3l1m9KzOv", "jB5ZWs0uqsLPN", "ipEqGNR1nINtqeP5fHPEDulQW"};
        CREATOR = new C3255Dp();
    }

    public SpliceInsertCommand(Parcel r7) {
        this.A06 = r7.readLong();
        boolean r5 = false;
        if (r7.readByte() != 1) goto L20;
        boolean r0 = true;
    L5:
        this.A0B = r0;
        if (r7.readByte() != 1) goto L19;
        boolean r1 = true;
    L8:
        this.A09 = r1;
        if (r7.readByte() != 1) goto L18;
        boolean r2 = true;
    L11:
        this.A0A = r2;
        if (r7.readByte() != 1) goto L17;
        boolean r3 = true;
    L14:
        this.A0C = r3;
        this.A05 = r7.readLong();
        this.A04 = r7.readLong();
        int r4 = r7.readInt();
        ArrayList r6 = new ArrayList(r4);
        int r8 = 0;
    L15:
        if (r8 >= r4) goto L21;
        r6.add(C3256Dq.A00(r7));
        r8 = r8 + 1;
        goto L15
    L21:
        this.A07 = Collections.unmodifiableList(r6);
        int componentSpliceListSize = r7.readByte();
        if (componentSpliceListSize != 1) goto L24;
        r5 = true;
    L24:
        this.A08 = r5;
        this.A03 = r7.readLong();
        int componentSpliceListSize2 = r7.readInt();
        this.A02 = componentSpliceListSize2;
        int componentSpliceListSize3 = r7.readInt();
        this.A00 = componentSpliceListSize3;
        int componentSpliceListSize4 = r7.readInt();
        this.A01 = componentSpliceListSize4;
        return;
    L17:
        r3 = false;
        goto L14
    L18:
        r2 = false;
        goto L11
    L19:
        r1 = false;
        goto L8
    L20:
        r0 = false;
        goto L5
    }

    public /* synthetic */ SpliceInsertCommand(Parcel r1, C3255Dp r2) {
        this(r1);
    }

    public static SpliceInsertCommand A00(C3361Hz r31, long r32, IB r34) {
        long r14 = r31.A0M();
        if ((r31.A0E() & TJ.FLAG_FORCESSE3) == 0) goto L36;
        boolean r16 = true;
    L5:
        boolean r17 = false;
        boolean outOfNetworkIndicator = false;
        boolean r19 = false;
        long r4 = -9223372036854775807L;
        List r6 = Collections.emptyList();
        int r28 = 0;
        int r29 = 0;
        int r30 = 0;
        boolean r25 = false;
        long r26 = -9223372036854775807L;
        if (r16 == true) goto L46;
        int r1 = r31.A0E();
        if (A0D[1].charAt(24) == '7') goto L38;
        A0D[4] = "wCIdN9eSc7apWAr1IiSVHk4IDh7dTuFq";
        if ((r1 & TJ.FLAG_FORCESSE3) == 0) goto L35;
        r17 = true;
    L13:
        if ((r1 & 64) == 0) goto L34;
        outOfNetworkIndicator = true;
    L16:
        if ((r1 & 32) == 0) goto L33;
        boolean autoReturn = true;
    L19:
        if ((r1 & 16) == 0) goto L32;
        r19 = true;
    L22:
        if (outOfNetworkIndicator == false) goto L25;
        if (r19 == true) goto L25;
        r4 = TimeSignalCommand.A00(r31, r32);
    L25:
        if (outOfNetworkIndicator == true) goto L39;
        int componentCount = r31.A0E();
        r6 = new ArrayList(componentCount);
        int r2 = 0;
    L27:
        if (r2 >= componentCount) goto L39;
        int componentTag = r31.A0E();
        long r0 = -9223372036854775807L;
        if (r19 == true) goto L31;
        r0 = TimeSignalCommand.A00(r31, r32);
    L31:
        r6.add(new C3256Dq(componentTag, r0, r34.A07(r0), null));
        r2 = r2 + 1;
    L39:
        if (autoReturn == false) goto L44;
        long r3 = r31.A0E();
        if ((r3 & 128) == 0) goto L47;
        r25 = true;
    L43:
        r26 = (1000 * (((r3 & 1) << 32) | r31.A0M())) / 90;
        goto L44
    L47:
        r25 = false;
    L44:
        r28 = r31.A0I();
        r29 = r31.A0E();
        r30 = r31.A0E();
        goto L46
    L32:
        r19 = false;
        goto L22
    L33:
        autoReturn = false;
        goto L19
    L34:
        outOfNetworkIndicator = false;
        goto L16
    L35:
        r17 = false;
        goto L13
    L38:
        throw new RuntimeException();
    L46:
        return new SpliceInsertCommand(r14, r16, r17, outOfNetworkIndicator, r19, r4, r34.A07(r4), r6, r25, r26, r28, r29, r30);
    L36:
        r16 = false;
        goto L5
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        r7.writeLong(this.A06);
        r7.writeByte(this.A0B ? 1 : 0);
        r7.writeByte(this.A09 ? 1 : 0);
        r7.writeByte(this.A0A ? 1 : 0);
        r7.writeByte(this.A0C ? 1 : 0);
        r7.writeLong(this.A05);
        r7.writeLong(this.A04);
        int r5 = this.A07.size();
        r7.writeInt(r5);
        int r4 = 0;
    L3:
        if (r4 >= r5) goto L9;
        List<C3256Dq> r3 = this.A07;
        if (A0D[3].length() != 32) goto L7;
        String[] r2 = A0D;
        r2[6] = "cIZczz40pT0Gu";
        r2[2] = "8BKfMUSS1QcQc";
        r3.get(r4).A01(r7);
        r4 = r4 + 1;
        goto L3
    L7:
        throw new RuntimeException();
    L9:
        r7.writeByte(this.A08 ? 1 : 0);
        r7.writeLong(this.A03);
        r7.writeInt(this.A02);
        r7.writeInt(this.A00);
        r7.writeInt(this.A01);
    }
}
