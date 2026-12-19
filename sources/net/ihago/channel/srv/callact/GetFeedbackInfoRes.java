package net.ihago.channel.srv.callact;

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
public final class GetFeedbackInfoRes extends AndroidMessage<GetFeedbackInfoRes, Builder> {
    public static final ProtoAdapter<GetFeedbackInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFeedbackInfoRes> CREATOR = null;
    public static final Integer DEFAULT_FLAG = null;
    public static final String DEFAULT_OFFICIAL_LABEL = "";
    public static final String DEFAULT_THEME_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActInfo#ADAPTER", tag = 10)
    public final ActInfo act_info;

    @WireField(adapter = "net.ihago.channel.srv.callact.AppraiseInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<AppraiseInfo> apprise_info;

    @WireField(adapter = "net.ihago.channel.srv.callact.FeedbackInfo#ADAPTER", tag = 14)
    public final FeedbackInfo feedback_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer flag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String official_label;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String theme_name;

    public static final class Builder extends Message.Builder<GetFeedbackInfoRes, Builder> {
        public ActInfo act_info;
        public List<AppraiseInfo> apprise_info;
        public FeedbackInfo feedback_info;
        public int flag;
        public String official_label;
        public Result result;
        public String theme_name;

        public Builder() {
            this.apprise_info = Internal.newMutableList();
        }

        public Builder act_info(ActInfo r1) {
            this.act_info = r1;
            return this;
        }

        public Builder apprise_info(List<AppraiseInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.apprise_info = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFeedbackInfoRes build() {
            return new GetFeedbackInfoRes(this.result, this.act_info, this.theme_name, this.apprise_info, Integer.valueOf(this.flag), this.feedback_info, this.official_label, super.buildUnknownFields());
        }

        public Builder feedback_info(FeedbackInfo r1) {
            this.feedback_info = r1;
            return this;
        }

        public Builder flag(Integer r1) {
            this.flag = r1.intValue();
            return this;
        }

        public Builder official_label(String r1) {
            this.official_label = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder theme_name(String r1) {
            this.theme_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFeedbackInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetFeedbackInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FLAG = 0;
    }

    public GetFeedbackInfoRes(Result r10, ActInfo r11, String r12, List<AppraiseInfo> r13, Integer r14, FeedbackInfo r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetFeedbackInfoRes(Result r2, ActInfo r3, String r4, List<AppraiseInfo> r5, Integer r6, FeedbackInfo r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.act_info = r3;
        this.theme_name = r4;
        this.apprise_info = Internal.immutableCopyOf("apprise_info", r5);
        this.flag = r6;
        this.feedback_info = r7;
        this.official_label = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFeedbackInfoRes) == true) goto L8;
        return false;
    L8:
        GetFeedbackInfoRes r6 = (GetFeedbackInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.act_info, r6.act_info) == false) goto L25;
        if (Internal.equals(this.theme_name, r6.theme_name) == false) goto L25;
        if (this.apprise_info.equals(r6.apprise_info) == false) goto L25;
        if (Internal.equals(this.flag, r6.flag) == false) goto L25;
        if (Internal.equals(this.feedback_info, r6.feedback_info) == false) goto L25;
        if (Internal.equals(this.official_label, r6.official_label) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ActInfo r6 = this.act_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.theme_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.apprise_info.hashCode()) * 37;
        Integer r12 = this.flag;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        FeedbackInfo r15 = this.feedback_info;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.official_label;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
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
        r0.act_info = this.act_info;
        r0.theme_name = this.theme_name;
        r0.apprise_info = Internal.copyOf(this.apprise_info);
        r0.flag = this.flag.intValue();
        r0.feedback_info = this.feedback_info;
        r0.official_label = this.official_label;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
