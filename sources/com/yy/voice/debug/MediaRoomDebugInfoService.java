package com.yy.voice.debug;

import com.yy.weight.extensions.k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class MediaRoomDebugInfoService implements a {

    @NotNull
    private final MediaRoomDebugInfoData a;

    public MediaRoomDebugInfoService() {
        this.a = new MediaRoomDebugInfoData();
    }

    public static final /* synthetic */ String b(MediaRoomDebugInfoService r0) {
        return r0.p();
    }

    public static final /* synthetic */ String c(MediaRoomDebugInfoService r0) {
        return r0.q();
    }

    public static final /* synthetic */ void d(MediaRoomDebugInfoService r0, String r1, boolean r2) {
        r0.s(r1, r2);
    }

    public static final /* synthetic */ String e(MediaRoomDebugInfoService r0, long r1) {
        return r0.t(r1);
    }

    public static final /* synthetic */ String f(MediaRoomDebugInfoService r0, String r1) {
        return r0.u(r1);
    }

    public static final /* synthetic */ String h(MediaRoomDebugInfoService r0, long r1, String r3) {
        return r0.v(r1, r3);
    }

    public static final /* synthetic */ String i(MediaRoomDebugInfoService r0) {
        return r0.x();
    }

    public static final /* synthetic */ String l(MediaRoomDebugInfoService r0) {
        return r0.y();
    }

    public static final /* synthetic */ void n(MediaRoomDebugInfoService r0, String r1, List r2) {
        r0.z(r1, r2);
    }

    private final String p() {
        return "Compress";
    }

    private final String q() {
        return "EQ";
    }

    private final void s(final String r4, boolean r5) {
        if (r5 == false) goto L15;
        Iterator<HashMap<MediaDebugInfoKey, String>> r6 = getData().getDebugInfoList().iterator();
    L5:
        if (r6.hasNext() == false) goto L9;
        HashMap<MediaDebugInfoKey, String> r0 = r6.next();
        if (Intrinsics.c(r0.get(MediaDebugInfoKey.IDENTITY), r4) == false) goto L5;
    L10:
        if (r0 == null) goto L12;
        boolean r7 = true;
    L13:
        if (r7 == true) goto L20;
        com.yy.base.event.kvo.list.a<HashMap<MediaDebugInfoKey, String>> r8 = getData().getDebugInfoList();
        HashMap<MediaDebugInfoKey, String> r1 = new HashMap();
        r1.put(MediaDebugInfoKey.IDENTITY, r4);
        r1.put(MediaDebugInfoKey.VALUE, "[]");
        r8.add(r1);
        return;
    L20:
        return;
    L12:
        r7 = false;
        goto L13
    L9:
        r0 = null;
        goto L10
    L15:
        r.H(getData().getDebugInfoList(), new MediaRoomDebugInfoService$equalizerState$2(r4));
    }

    private final String t(long r3) {
        return "直播参数: " + r3;
    }

    private final String u(String r3) {
        return "流信息: " + r3;
    }

    private final String v(long r3, String r5) {
        return "观看中的流信息: " + r3 + " #" + r5 + '#';
    }

    private final String x() {
        return "Limiter";
    }

    private final String y() {
        return "Reverb";
    }

    private final void z(String r6, List<Float> r7) {
        Iterator<HashMap<MediaDebugInfoKey, String>> r0 = getData().getDebugInfoList().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if (Intrinsics.c(r0.next().get(MediaDebugInfoKey.IDENTITY), r6) == true) goto L10;
        r1 = r1 + 1;
    L10:
        if (r1 == (-1)) goto L15;
        com.yy.base.event.kvo.list.a<HashMap<MediaDebugInfoKey, String>> r8 = getData().getDebugInfoList();
        HashMap<MediaDebugInfoKey, String> r2 = getData().getDebugInfoList().get(r1);
        HashMap<MediaDebugInfoKey, String> r3 = r2;
        Intrinsics.checkNotNullExpressionValue(r3, "setEqualizerValue$lambda$3");
        r3.put(MediaDebugInfoKey.VALUE, r7.toString());
        Unit r9 = Unit.a;
        r8.set(r1, r2);
        return;
    L15:
        return;
    L9:
        r1 = -1;
        goto L10
    }

    @Override // com.yy.voice.debug.a
    public void Ag() {
        k.w(this, new MediaRoomDebugInfoService$onRoomDeactivate$1(this));
    }

    @Override // com.yy.voice.debug.a
    public void ay(final long r2, @NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, "identityId");
        k.w(this, new MediaRoomDebugInfoService$removeWatchingStream$1(this, r2, r4));
    }

    @Override // com.yy.voice.debug.a
    public void br(final long r8, @NotNull final String r10, @NotNull final HashMap<MediaDebugInfoKey, String> r11) {
        Intrinsics.checkNotNullParameter(r10, "identityId");
        Intrinsics.checkNotNullParameter(r11, "mediaDebugInfo");
        k.w(this, new MediaRoomDebugInfoService$updateWatchingStream$1(this, r8, r10, r11));
    }

    @Override // com.yy.voice.debug.a
    public void eB(final long r2, @NotNull final HashMap<MediaDebugInfoKey, String> r4) {
        Intrinsics.checkNotNullParameter(r4, "mediaDebugInfo");
        k.w(this, new MediaRoomDebugInfoService$addLiveStream$1(this, r2, r4));
    }

    @Override // com.yy.voice.debug.a
    public void g3(final long r8, @NotNull final String r10, @NotNull final HashMap<MediaDebugInfoKey, String> r11) {
        Intrinsics.checkNotNullParameter(r10, "identityId");
        Intrinsics.checkNotNullParameter(r11, "mediaDebugInfo");
        k.w(this, new MediaRoomDebugInfoService$addWatchingStream$1(this, r8, r10, r11));
    }

    @Override // com.yy.voice.debug.a
    @NotNull
    public MediaRoomDebugInfoData getData() {
        return this.a;
    }

    @Override // com.yy.voice.debug.a
    public void ly(@NotNull final List<Float> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        k.w(this, new MediaRoomDebugInfoService$setEq$1(this, r2));
    }

    @Override // com.yy.voice.debug.a
    public void ro(final long r2) {
        k.w(this, new MediaRoomDebugInfoService$removeLiveStream$1(this, r2));
    }

    @Override // com.yy.voice.debug.a
    public void v8(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        k.w(this, new MediaRoomDebugInfoService$onRoomActivate$1(this, r2));
    }
}
