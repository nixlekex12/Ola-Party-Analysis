package com.yy.hiyo.component.publicscreen.msg;

import biz.IMSecType;
import com.yy.hiyo.channel.base.bean.MsgSection;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MsgSection a(@NotNull String r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, "nick");
            Intrinsics.checkNotNullParameter(r7, "robotUid");
            MsgSection r1 = new MsgSection();
            JSONObject r2 = com.yy.base.utils.json.a.e();
            r2.put("nick", r4);
            r2.put("uid", r5);
            r2.put("robotId", r7);
            r1.setContent(r2.toString());
            r1.setType(IMSecType.IST_TAT.getValue());
            return r1;
        }

        @JvmStatic
        @NotNull
        public final MsgSection b(@NotNull String r4, long r5) {
            Intrinsics.checkNotNullParameter(r4, "nick");
            MsgSection r1 = new MsgSection();
            JSONObject r2 = com.yy.base.utils.json.a.e();
            r2.put("nick", r4);
            r2.put("uid", r5);
            r1.setContent(r2.toString());
            r1.setType(IMSecType.IST_TAT.getValue());
            return r1;
        }
    }

    static {
        a = new a(null);
    }

    @JvmStatic
    @NotNull
    public static final MsgSection a(@NotNull String r1, long r2) {
        return a.b(r1, r2);
    }
}
