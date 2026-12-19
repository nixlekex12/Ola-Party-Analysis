package net.ihago.money.api.userlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPersonalCenterInfoRes extends AndroidMessage<GetPersonalCenterInfoRes, Builder> {
    public static final ProtoAdapter<GetPersonalCenterInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPersonalCenterInfoRes> CREATOR = null;
    public static final String DEFAULT_DESC = "";
    public static final Long DEFAULT_EXP = null;
    public static final String DEFAULT_EXP_PIC_URL = "";
    public static final Long DEFAULT_LEVEL = null;
    public static final Boolean DEFAULT_SHOW_GUIDE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long exp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String exp_pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long level;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean show_guide;

    public static final class Builder extends Message.Builder<GetPersonalCenterInfoRes, Builder> {
        public String desc;
        public long exp;
        public String exp_pic_url;
        public long level;
        public Result result;
        public boolean show_guide;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPersonalCenterInfoRes build() {
            return new GetPersonalCenterInfoRes(this.result, Long.valueOf(this.level), Long.valueOf(this.exp), Boolean.valueOf(this.show_guide), this.exp_pic_url, this.desc, super.buildUnknownFields());
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder exp(Long r3) {
            this.exp = r3.longValue();
            return this;
        }

        public Builder exp_pic_url(String r1) {
            this.exp_pic_url = r1;
            return this;
        }

        public Builder level(Long r3) {
            this.level = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show_guide(Boolean r1) {
            this.show_guide = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetPersonalCenterInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetPersonalCenterInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0L;
        DEFAULT_EXP = 0L;
        DEFAULT_SHOW_GUIDE = Boolean.FALSE;
    }

    public GetPersonalCenterInfoRes(Result r9, Long r10, Long r11, Boolean r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetPersonalCenterInfoRes(Result r2, Long r3, Long r4, Boolean r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.level = r3;
        this.exp = r4;
        this.show_guide = r5;
        this.exp_pic_url = r6;
        this.desc = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPersonalCenterInfoRes) == true) goto L8;
        return false;
    L8:
        GetPersonalCenterInfoRes r6 = (GetPersonalCenterInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.level, r6.level) == false) goto L23;
        if (Internal.equals(this.exp, r6.exp) == false) goto L23;
        if (Internal.equals(this.show_guide, r6.show_guide) == false) goto L23;
        if (Internal.equals(this.exp_pic_url, r6.exp_pic_url) == false) goto L23;
        if (Internal.equals(this.desc, r6.desc) == false) goto L23;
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
        Long r6 = this.level;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.exp;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.show_guide;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.exp_pic_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.desc;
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
        r0.level = this.level.longValue();
        r0.exp = this.exp.longValue();
        r0.show_guide = this.show_guide.booleanValue();
        r0.exp_pic_url = this.exp_pic_url;
        r0.desc = this.desc;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
