package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelNewPostMsg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends d {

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

    public k() {
    }

    private final void g(String r8, ChannelNewPostMsg r9) {
        List<MsgSection> r10 = r9.getSections();
        if (r10 != null) goto L5;
        return;
    L5:
        if ((!r10.isEmpty()) == false) goto L21;
        Iterator<MsgSection> r11 = r10.iterator();
    L8:
        if (r11.hasNext() == false) goto L22;
        String r0 = r11.next().getContent();
        com.yy.base.logger.m.l("ChannelNewPostTransform", "hide sys msg content:%s", new Object[]{r0});
        JSONObject r2 = com.yy.base.utils.json.a.f(r0);     // Catch: JSONException -> L12
        r9.setPostUid(r2.optLong("post_uid"));     // Catch: JSONException -> L12
        String r5 = r2.optString("pid");     // Catch: JSONException -> L12
        Intrinsics.checkNotNullExpressionValue(r5, "jsonObject.optString(\"pid\")");     // Catch: JSONException -> L12
        r9.setPostId(r5);     // Catch: JSONException -> L12
        String r3 = r2.optString("cid");     // Catch: JSONException -> L12
        Intrinsics.checkNotNullExpressionValue(r3, "jsonObject.optString(\"cid\")");     // Catch: JSONException -> L12
        r9.setChannelId(r3);     // Catch: JSONException -> L12
    L12:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("ChannelNewPostTransform", "parse hide msg exception!!!content:%s", new Object[]{r0});
        goto L8
    L22:
        return;
    }

    @NotNull
    public BaseImMsg f(@Nullable String r2, @Nullable BaseImMsg r3) {
        ChannelNewPostMsg r0 = new ChannelNewPostMsg(r3);
        g(r2, r0);
        return r0;
    }
}
