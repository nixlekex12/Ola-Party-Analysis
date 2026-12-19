package tv.athena.live.player.vodplayer.utils;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.transvod.player.VodPlayer;
import com.yy.transvod.player.common.MixVideoExtraInfo;
import com.yy.transvod.player.common.VideoExtraInfo;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.ntp.d;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {
    public static final a a = null;

    /* JADX INFO: renamed from: tv.athena.live.player.vodplayer.utils.a$a, reason: collision with other inner class name */
    @Metadata
    public interface InterfaceC2879a {
        void a(@NotNull String r1, @NotNull String r2, @NotNull byte[] r3);

        void b(@Nullable VodPlayer r1, @Nullable ArrayList<MixVideoExtraInfo> r2);

        void c(@Nullable ArrayList<VideoExtraInfo> r1);
    }

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@Nullable VodPlayer r33, @NotNull String r34, @Nullable byte[] r35, @Nullable InterfaceC2879a r36) {
        InterfaceC2879a r2 = r36;
        Intrinsics.g(r34, RemoteMessageConst.Notification.URL);
        if (r35 == null) goto L118;
        int r3 = r35.length;     // Catch: Exception -> L98
        ArrayList<VideoExtraInfo> r4 = new ArrayList();     // Catch: Exception -> L98
        ArrayList<MixVideoExtraInfo> r5 = new ArrayList();     // Catch: Exception -> L98
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r7 > (r3 - 3)) goto L88;
        int r8 = (int) d.h(r35[r7], r35[r7 + 1]);     // Catch: Exception -> L98
        int r10 = r7 + r8;     // Catch: Exception -> L98
        if (r10 > r3) goto L88;
        int r11 = d.m(r35[r7 + 2]);     // Catch: Exception -> L98
        int r12 = 2;
        if (r11 != 2) goto L13;
        r3 = r3;
        r4 = r4;
        InterfaceC2879a r9 = r2;
        ArrayList<MixVideoExtraInfo> r13 = r5;
        int r14 = r10;
        if (r8 <= 2) goto L86;
        int r15 = r7 + 3;     // Catch: Exception -> L98
        int r16 = (int) d.h(r35[r15], r35[r15 + 1]);     // Catch: Exception -> L98
        if (r16 <= 0) goto L86;
        if (r16 > ((r8 - 3) - 2)) goto L86;
        VideoExtraInfo r17 = new VideoExtraInfo();     // Catch: Exception -> L98
        r17.mUrl = r34;     // Catch: Exception -> L98
        byte[] r18 = new byte[r16];     // Catch: Exception -> L98
        r17.mStrExtraInfo = r18;     // Catch: Exception -> L98
        System.arraycopy(r35, r15 + 2, r18, 0, r16);     // Catch: Exception -> L98
        r4 = r4;
        r4.add(r17);     // Catch: Exception -> L98
    L87:
        r7 = r14;
        r6 = 0;
        r5 = r13;
        r2 = r9;
        r3 = r3;
    L86:
        r4 = r4;
        goto L87
    L13:
        if (r11 == 4) goto L15;
        r3 = r3;
        r9 = r2;
        r13 = r5;
        r14 = r10;
        goto L87
    L15:
        int r19 = r7 + 3;     // Catch: Exception -> L98
        int r110 = d.m(r35[r19]);     // Catch: Exception -> L98
        int r20 = r19 + 1;     // Catch: Exception -> L98
        int r21 = r8 - 4;     // Catch: Exception -> L98
        int r111 = 0;
    L16:
        if (r111 >= r110) goto L70;
        if (r20 > r10) goto L70;
        int r112 = r10;
        int r113 = (int) d.h(r35[r20], r35[r20 + 1]);     // Catch: Exception -> L98
        r20 = r20 + 2;     // Catch: Exception -> L98
        int r114 = r113 - r12;     // Catch: Exception -> L98
        int r22 = r21 - r12;     // Catch: Exception -> L98
        if (1 > r114) goto L69;
        if (r22 < r114) goto L69;
        int r23 = r20 + r114;     // Catch: Exception -> L98
        int r24 = r22 - r114;     // Catch: Exception -> L98
        int r115 = d.m(r35[r20]);     // Catch: Exception -> L98
        int r25 = r20 + 1;     // Catch: Exception -> L98
        int r116 = r114 - 1;     // Catch: Exception -> L98
        if (r115 <= r116) goto L26;
    L25:
        r3 = r3;
        r4 = r4;
        int r117 = r24;
        r23 = r23;
        r110 = r110;
        r111 = r111;
        r2 = r2;
        r5 = r5;
    L67:
        r111 = r111 + 1;     // Catch: Exception -> L98
        r5 = r5;
        r2 = r2;
        r10 = r112;
        r3 = r3;
        r21 = r117;
        r4 = r4;
        r20 = r23;
        r110 = r110;
        r6 = 0;
        r12 = 2;
        goto L16
    L26:
        byte[] r118 = new byte[r115];     // Catch: Exception -> L98
        System.arraycopy(r35, r25, r118, r6, r115);     // Catch: Exception -> L98
        String r26 = new String(r118, kotlin.text.b.b);     // Catch: Exception -> L98
        int r27 = r25 + r115;     // Catch: Exception -> L98
        int r119 = r116 - r115;     // Catch: Exception -> L98
        if (r119 < 2) goto L25;
        int r120 = (int) d.h(r35[r27], r35[r27 + 1]);     // Catch: Exception -> L98
        int r28 = r27 + 2;     // Catch: Exception -> L98
        int r121 = r119 - 2;     // Catch: Exception -> L98
        if (r120 > r121) goto L25;
        if (r120 <= 0) goto L36;
        VideoExtraInfo r122 = new VideoExtraInfo();     // Catch: Exception -> L98
        r122.mUrl = r34;     // Catch: Exception -> L98
        r122.mUid = r26;     // Catch: Exception -> L98
        byte[] r123 = new byte[r120];     // Catch: Exception -> L98
        r122.mStrExtraInfo = r123;     // Catch: Exception -> L98
        System.arraycopy(r35, r28, r123, 0, r120);     // Catch: Exception -> L98
        r4.add(r122);     // Catch: Exception -> L98
        r28 = r28 + r120;     // Catch: Exception -> L98
        r121 = r121 - r120;     // Catch: Exception -> L98
    L36:
        if (r121 >= 1) goto L39;
        r117 = r24;
    L38:
        r23 = r23;
        r110 = r110;
        r111 = r111;
        goto L67
    L39:
        int r29 = d.m(r35[r28]);     // Catch: Exception -> L98
        MixVideoExtraInfo r124 = new MixVideoExtraInfo();     // Catch: Exception -> L98
        int r125 = r28 + 1;     // Catch: Exception -> L98
        int r126 = r121 - 1;     // Catch: Exception -> L98
        r117 = r24;
        if ((r29 & 1) == 1) goto L42;
        int r210 = r29;
        int r127 = r126;
    L47:
        if ((r210 & 2) != 2) goto L50;
        r124.content = 1;     // Catch: Exception -> L98
    L50:
        if ((r210 & 4) != 4) goto L52;
        r124.content = 2;     // Catch: Exception -> L98
    L52:
        r5 = r5;
        r5.add(r124);     // Catch: Exception -> L98
        if (r127 >= 2) goto L56;
    L54:
        r2 = r36;
        goto L67
    L56:
        if (r35.length <= r125) goto L54;
        int r30 = r125 + 1;     // Catch: Exception -> L98
        int r31 = (int) d.h(r35[r125], r35[r30]);     // Catch: Exception -> L98
        if (r31 > (r127 - 2)) goto L54;
        if (r31 <= 0) goto L62;
    L64:
        byte[] r32 = new byte[r31];     // Catch: Exception -> L98
        System.arraycopy(r35, r125 + 2, r32, 0, r31);     // Catch: Exception -> L98
        r2 = r36;
        if (r2 == null) goto L67;
        r2.a(r34, r26, r32);     // Catch: Exception -> L98
        Unit r37 = Unit.a;     // Catch: Exception -> L98
        goto L67
    L62:
        if (r35.length >= (r30 + r31)) goto L64;
    L42:
        if (r126 < 23) goto L38;
        int r128 = d.m(r35[r125]);     // Catch: Exception -> L98
        int r129 = d.m(r35[r28 + 2]);     // Catch: Exception -> L98
        int r38 = (int) d.h(r35[r28 + 3], r35[r28 + 4]);     // Catch: Exception -> L98
        int r39 = (int) d.h(r35[r28 + 5], r35[r28 + 6]);     // Catch: Exception -> L98
        int r40 = (int) d.h(r35[r28 + 7], r35[r28 + 8]);     // Catch: Exception -> L98
        r210 = r29;
        int r41 = (int) d.h(r35[r28 + 9], r35[r28 + 10]);     // Catch: Exception -> L98
        int r42 = (int) d.h(r35[r28 + 11], r35[r28 + 12]);     // Catch: Exception -> L98
        int r130 = (int) d.h(r35[r28 + 13], r35[r28 + 14]);     // Catch: Exception -> L98
        int r131 = (int) d.h(r35[r28 + 15], r35[r28 + 16]);     // Catch: Exception -> L98
        int r132 = (int) d.h(r35[r28 + 17], r35[r28 + 18]);     // Catch: Exception -> L98
        int r133 = (int) d.h(r35[r28 + 19], r35[r28 + 20]);     // Catch: Exception -> L98
        int r43 = (int) d.h(r35[r28 + 21], r35[r28 + 22]);     // Catch: Exception -> L98
        r124.url = r34;     // Catch: Exception -> L98
        r124.uid = r26;     // Catch: Exception -> L98
        r124.alpha = (float) (((double) r128) / 255.0d);     // Catch: Exception -> L98
        r124.zOrder = r129;     // Catch: Exception -> L98
        r124.width = r38;     // Catch: Exception -> L98
        r124.height = r39;     // Catch: Exception -> L98
        r124.cropX = r40;     // Catch: Exception -> L98
        r124.cropY = r41;     // Catch: Exception -> L98
        r124.cropW = r42;     // Catch: Exception -> L98
        r124.cropH = r130;     // Catch: Exception -> L98
        r124.layoutX = r131;     // Catch: Exception -> L98
        r124.layoutY = r132;     // Catch: Exception -> L98
        r124.layoutW = r133;     // Catch: Exception -> L98
        r124.layoutH = r43;     // Catch: Exception -> L98
        r124.content = 0;     // Catch: Exception -> L98
        r127 = r126 - 22;     // Catch: Exception -> L98
        r125 = r28 + 23;     // Catch: Exception -> L98
    L69:
        r9 = r2;
        r13 = r5;
        r14 = r112;
        if ((r20 + 4) > r14) goto L86;
        if ((!r13.isEmpty()) == false) goto L86;
        int r44 = (int) d.h(r35[r20], r35[r20 + 1]);     // Catch: Exception -> L98
        int r45 = (int) d.h(r35[r20 + 2], r35[r20 + 3]);     // Catch: Exception -> L98
        Iterator<MixVideoExtraInfo> r46 = r13.iterator();     // Catch: Exception -> L98
    L77:
        if (r46.hasNext() == false) goto L86;
        MixVideoExtraInfo r47 = r46.next();     // Catch: Exception -> L98
        r47.canvasW = r44;     // Catch: Exception -> L98
        r47.canvasH = r45;     // Catch: Exception -> L98
    L70:
        r112 = r10;
    L88:
        InterfaceC2879a r48 = r2;
        ArrayList<MixVideoExtraInfo> r49 = r5;
        if (r48 != null) goto L91;
        return;
    L91:
        if ((!r4.isEmpty()) == false) goto L94;
        r48.c(r4);     // Catch: Exception -> L98
    L94:
        if ((!r49.isEmpty()) == false) goto L96;
        r48.b(r33, r49);     // Catch: Exception -> L98
    L96:
        Unit r0 = Unit.a;     // Catch: Exception -> L98
        return;
    L98:
        e = move-exception;
        tv.athena.live.utils.a.d("SeiParseUtil", "onSEIOriginalData", e);
        return;
    }
}
