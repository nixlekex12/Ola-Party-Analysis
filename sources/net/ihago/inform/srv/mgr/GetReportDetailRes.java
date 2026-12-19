package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetReportDetailRes extends AndroidMessage<GetReportDetailRes, Builder> {
    public static final ProtoAdapter<GetReportDetailRes> ADAPTER = null;
    public static final Parcelable.Creator<GetReportDetailRes> CREATOR = null;
    public static final String DEFAULT_NICK = "";
    public static final String DEFAULT_REASON = "";
    public static final String DEFAULT_TIPS = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> imgs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String reason;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> texts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String tips;

    public static final class Builder extends Message.Builder<GetReportDetailRes, Builder> {
        public List<String> imgs;
        public String nick;
        public String reason;
        public Result result;
        public List<String> texts;
        public String tips;

        public Builder() {
            this.texts = Internal.newMutableList();
            this.imgs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetReportDetailRes build() {
            return new GetReportDetailRes(this.result, this.texts, this.imgs, this.tips, this.nick, this.reason, super.buildUnknownFields());
        }

        public Builder imgs(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.imgs = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder reason(String r1) {
            this.reason = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder texts(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.texts = r1;
            return this;
        }

        public Builder tips(String r1) {
            this.tips = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetReportDetailRes> r0 = ProtoAdapter.newMessageAdapter(GetReportDetailRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetReportDetailRes(Result r9, List<String> r10, List<String> r11, String r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetReportDetailRes(Result r2, List<String> r3, List<String> r4, String r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.texts = Internal.immutableCopyOf("texts", r3);
        this.imgs = Internal.immutableCopyOf("imgs", r4);
        this.tips = r5;
        this.nick = r6;
        this.reason = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetReportDetailRes) == true) goto L8;
        return false;
    L8:
        GetReportDetailRes r6 = (GetReportDetailRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (this.texts.equals(r6.texts) == false) goto L23;
        if (this.imgs.equals(r6.imgs) == false) goto L23;
        if (Internal.equals(this.tips, r6.tips) == false) goto L23;
        if (Internal.equals(this.nick, r6.nick) == false) goto L23;
        if (Internal.equals(this.reason, r6.reason) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.texts.hashCode()) * 37) + this.imgs.hashCode()) * 37;
        String r6 = this.tips;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.nick;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.reason;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.texts = Internal.copyOf(this.texts);
        r0.imgs = Internal.copyOf(this.imgs);
        r0.tips = this.tips;
        r0.nick = this.nick;
        r0.reason = this.reason;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
