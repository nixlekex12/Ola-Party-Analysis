package com.yy.hiyo.component.publicscreen.msg;

import biz.IMReplyInfo;
import biz.ReplyReference;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ReplyTextMsg extends PureTextMsg {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_quote_text")
    @NotNull
    private String quoteText;
    private long quoteTs;

    @NotNull
    private String rootId;
    private long rootTs;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public ReplyTextMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super(r2);
        this.quoteText = "";
        this.rootId = "";
    }

    public ReplyTextMsg(@NotNull String r2, long r3, @NotNull String r5, long r6, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r2, "rootId");
        Intrinsics.checkNotNullParameter(r5, "quoteId");
        Intrinsics.checkNotNullParameter(r8, "quoteText");
        this.quoteText = "";
        this.rootId = r2;
        this.rootTs = r3;
        this.quoteId = r5;
        this.quoteTs = r6;
        setQuoteText(r8);
    }

    @NotNull
    public final String getQuoteText() {
        return this.quoteText;
    }

    @NotNull
    public final String getRootId() {
        return this.rootId;
    }

    public final long getRootTs() {
        return this.rootTs;
    }

    public final void jsonToQuote(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "json");
        IMReplyInfo r6 = (IMReplyInfo) com.yy.base.utils.json.a.j(r5, IMReplyInfo.class);
        if (r6 == null) goto L6;
        String r2 = r6.root_reply_to.uuid;
        Intrinsics.checkNotNullExpressionValue(r2, "replyInfo.root_reply_to.uuid");
        this.rootId = r2;
        Long r3 = r6.root_reply_to.timestamp;
        Intrinsics.checkNotNullExpressionValue(r3, "replyInfo.root_reply_to.timestamp");
        this.rootTs = r3.longValue();
        ReplyReference r4 = r6.reply_to;
        this.quoteId = r4.uuid;
        Long r7 = r4.timestamp;
        Intrinsics.checkNotNullExpressionValue(r7, "replyInfo.reply_to.timestamp");
        this.quoteTs = r7.longValue();
        String r8 = r6.reference_summary;
        Intrinsics.checkNotNullExpressionValue(r8, "replyInfo.reference_summary");
        setQuoteText(r8);
        m.l("ReplyMsgTransform", "parse quoteInfo, rootId = " + this.rootId + ", quoteId = " + this.quoteId, new Object[0]);
        return;
    L6:
        if (com.yy.base.utils.g.e() == true) goto L10;
        m.d("ReplyMsgTransform", "replyInfo parse fail", new Object[0]);
        return;
    L10:
        throw new IllegalStateException("replyInfo parse fail");
    }

    @NotNull
    public final String quoteToJson() {
        ReplyReference r0 = new ReplyReference.Builder().uuid(this.rootId).timestamp(Long.valueOf(this.rootTs)).build();
        ReplyReference r1 = new ReplyReference.Builder().uuid(this.quoteId).timestamp(Long.valueOf(this.quoteTs)).build();
        String r2 = com.yy.base.utils.json.a.o(new IMReplyInfo.Builder().reference_summary(this.quoteText).root_reply_to(r0).reply_to(r1).build());
        Intrinsics.checkNotNullExpressionValue(r2, "toJson(replyInfo)");
        return r2;
    }

    public final void setQuoteText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_quote_text", r2);
    }

    public final void setRootId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.rootId = r2;
    }

    public final void setRootTs(long r1) {
        this.rootTs = r1;
    }
}
