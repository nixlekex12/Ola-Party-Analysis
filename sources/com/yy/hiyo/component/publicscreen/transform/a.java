package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.AchorSitDownMsg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends d {

    @NotNull
    public static final C1799a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.transform.a$a, reason: collision with other inner class name */
    public static final class C1799a {
        private C1799a() {
        }

        public /* synthetic */ C1799a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C1799a(null);
    }

    public a() {
    }

    private final void g(String r7, AchorSitDownMsg r8) {
        List<MsgSection> r9 = r8.getSections();
        if (r9 != null) goto L5;
        return;
    L5:
        if ((!r9.isEmpty()) == false) goto L20;
        Iterator<MsgSection> r10 = r9.iterator();
    L8:
        if (r10.hasNext() == false) goto L21;
        String r0 = r10.next().getContent();
        com.yy.base.logger.m.l("AchorSitDownMsgTransform", "hide sys msg content:%s", new Object[]{r0});
        JSONObject r2 = com.yy.base.utils.json.a.f(r0);     // Catch: JSONException -> L12
        String r4 = r2.optString("pid");     // Catch: JSONException -> L12
        Intrinsics.checkNotNullExpressionValue(r4, "jsonObject.optString(\"pid\")");     // Catch: JSONException -> L12
        r8.setParentId(r4);     // Catch: JSONException -> L12
        String r5 = r2.optString("gid");     // Catch: JSONException -> L12
        Intrinsics.checkNotNullExpressionValue(r5, "jsonObject.optString(\"gid\")");     // Catch: JSONException -> L12
        r8.setGid(r5);     // Catch: JSONException -> L12
        String r6 = r2.optString("cid");     // Catch: JSONException -> L12
        Intrinsics.checkNotNullExpressionValue(r6, "jsonObject.optString(\"cid\")");     // Catch: JSONException -> L12
        r8.setChannelId(r6);     // Catch: JSONException -> L12
        r8.setPluginType(r2.optInt("plugin_type"));     // Catch: JSONException -> L12
        r8.setSitdownUid(r2.optLong("sit_down_uid"));     // Catch: JSONException -> L12
    L12:
        com.yy.base.logger.m.d("ChannelNewPostTransform", "parse hide msg exception!!!content:%s", new Object[]{r0});
        goto L8
    L21:
        return;
    }

    @NotNull
    public BaseImMsg f(@Nullable String r2, @Nullable BaseImMsg r3) {
        AchorSitDownMsg r0 = new AchorSitDownMsg(r3);
        g(r2, r0);
        return r0;
    }
}
