package net.ihago.base.srv.questionnaire;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetQARes extends AndroidMessage<GetQARes, Builder> {
    public static final ProtoAdapter<GetQARes> ADAPTER = null;
    public static final Parcelable.Creator<GetQARes> CREATOR = null;
    public static final String DEFAULT_BACKGROUND = "";
    public static final String DEFAULT_HEAD_IMG = "";
    public static final String DEFAULT_INTRO = "";
    public static final String DEFAULT_QR_CODE = "";
    public static final String DEFAULT_SUBMIT_MSG = "";
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String head_img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String intro;

    @WireField(adapter = "net.ihago.base.srv.questionnaire.QAConf#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<QAConf> list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String qr_code;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String submit_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String url;

    public static final class Builder extends Message.Builder<GetQARes, Builder> {
        public String background;
        public String head_img;
        public String intro;
        public List<QAConf> list;
        public String qr_code;
        public Result result;
        public String submit_msg;
        public String url;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        public Builder background(String r1) {
            this.background = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetQARes build() {
            return new GetQARes(this.result, this.url, this.qr_code, this.submit_msg, this.intro, this.head_img, this.background, this.list, super.buildUnknownFields());
        }

        public Builder head_img(String r1) {
            this.head_img = r1;
            return this;
        }

        public Builder intro(String r1) {
            this.intro = r1;
            return this;
        }

        public Builder list(List<QAConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder qr_code(String r1) {
            this.qr_code = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder submit_msg(String r1) {
            this.submit_msg = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetQARes> r0 = ProtoAdapter.newMessageAdapter(GetQARes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetQARes(Result r11, String r12, String r13, String r14, String r15, String r16, String r17, List<QAConf> r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetQARes(Result r2, String r3, String r4, String r5, String r6, String r7, String r8, List<QAConf> r9, ByteString r10) {
        super(ADAPTER, r10);
        this.result = r2;
        this.url = r3;
        this.qr_code = r4;
        this.submit_msg = r5;
        this.intro = r6;
        this.head_img = r7;
        this.background = r8;
        this.list = Internal.immutableCopyOf("list", r9);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetQARes) == true) goto L8;
        return false;
    L8:
        GetQARes r6 = (GetQARes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (Internal.equals(this.url, r6.url) == false) goto L27;
        if (Internal.equals(this.qr_code, r6.qr_code) == false) goto L27;
        if (Internal.equals(this.submit_msg, r6.submit_msg) == false) goto L27;
        if (Internal.equals(this.intro, r6.intro) == false) goto L27;
        if (Internal.equals(this.head_img, r6.head_img) == false) goto L27;
        if (Internal.equals(this.background, r6.background) == false) goto L27;
        if (this.list.equals(r6.list) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.qr_code;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.submit_msg;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.intro;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.head_img;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.background;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = ((r20 + r3) * 37) + this.list.hashCode();
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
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
    L33:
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
        r0.url = this.url;
        r0.qr_code = this.qr_code;
        r0.submit_msg = this.submit_msg;
        r0.intro = this.intro;
        r0.head_img = this.head_img;
        r0.background = this.background;
        r0.list = Internal.copyOf(this.list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
