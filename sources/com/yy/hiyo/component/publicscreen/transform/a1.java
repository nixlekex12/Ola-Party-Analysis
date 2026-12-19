package com.yy.hiyo.component.publicscreen.transform;

import biz.IMSecType;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.VideoMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends d {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public a1() {
    }

    private final void g(VideoMsg r7) {
        if (com.yy.base.utils.r.f(r7.getSections()) == true) goto L22;
        Iterator<MsgSection> r0 = r7.getSections().iterator();     // Catch: Exception -> L14
    L6:
        if (r0.hasNext() == false) goto L24;
        MsgSection r1 = r0.next();     // Catch: Exception -> L14
        if (r1.getType() != IMSecType.IST_VIDEO.getValue()) goto L6;
        r7.setVideoUrl(r1.getContent());     // Catch: Exception -> L14
        String r2 = r1.getExtention();     // Catch: Exception -> L14
        if (p1.G(r2) == false) goto L12;
        JSONObject r3 = com.yy.base.utils.json.a.f(r2);     // Catch: Exception -> L14
        int r4 = r3.optInt("width");     // Catch: Exception -> L14
        int r5 = r3.optInt("height");     // Catch: Exception -> L14
        long r6 = r3.optLong("duration");     // Catch: Exception -> L14
        String r8 = r3.optString("coverUrl");     // Catch: Exception -> L14
        r7.setWidth(r4);     // Catch: Exception -> L14
        r7.setHeight(r5);     // Catch: Exception -> L14
        r7.setDuration(r6);     // Catch: Exception -> L14
        r7.setCoverUrl(r8);     // Catch: Exception -> L14
    L12:
        r7.setDataChange(new Object());     // Catch: Exception -> L14
        return;
    L24:
        return;
    L14:
        e = move-exception;
        com.yy.base.logger.m.d("VideoMsgTransform", "msgTransform !!!" + e, new Object[0]);
        return;
    }

    @NotNull
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        VideoMsg r3 = new VideoMsg(r2);
        g(r3);
        return r3;
    }
}
