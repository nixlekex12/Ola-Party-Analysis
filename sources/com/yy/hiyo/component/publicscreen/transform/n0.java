package com.yy.hiyo.component.publicscreen.transform;

import biz.IMSecType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ReplyTextMsg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class n0 extends d {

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

    public n0() {
    }

    @NotNull
    public ReplyTextMsg f(@NotNull String r4, @NotNull BaseImMsg r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r5, "msgItem");
        ReplyTextMsg r6 = new ReplyTextMsg(r5);
        k0.i(r6);
        List<MsgSection> r7 = r5.getSections();
        Intrinsics.checkNotNullExpressionValue(r7, "msgItem.sections");
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L11;
        Object r0 = r8.next();
        if (((MsgSection) r0).getType() != IMSecType.IST_CHANNEL_IM_REPLY.getValue()) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L4;
    L12:
        MsgSection r2 = (MsgSection) r0;
        if (r2 == null) goto L15;
        String r9 = r2.getContent();
        Intrinsics.checkNotNullExpressionValue(r9, "it.content");
        r6.jsonToQuote(r9);
    L15:
        return r6;
    L8:
        r1 = false;
        goto L9
    L11:
        r0 = null;
        goto L12
    }
}
