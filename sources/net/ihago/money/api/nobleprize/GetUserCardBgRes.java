package net.ihago.money.api.nobleprize;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserCardBgRes extends AndroidMessage<GetUserCardBgRes, Builder> {
    public static final ProtoAdapter<GetUserCardBgRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserCardBgRes> CREATOR = null;
    public static final String DEFAULT_BG_URL = "";
    public static final String DEFAULT_BG_URL_BODY = "";
    public static final String DEFAULT_BG_URL_HEAD = "";
    public static final Boolean DEFAULT_HAS = null;
    public static final Integer DEFAULT_PRIZE_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String bg_url_body;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String bg_url_head;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean has;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer prize_id;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetUserCardBgRes, Builder> {
        public String bg_url;
        public String bg_url_body;
        public String bg_url_head;
        public boolean has;
        public int prize_id;
        public Result result;

        public Builder() {
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        public Builder bg_url_body(String r1) {
            this.bg_url_body = r1;
            return this;
        }

        public Builder bg_url_head(String r1) {
            this.bg_url_head = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserCardBgRes build() {
            return new GetUserCardBgRes(this.result, Boolean.valueOf(this.has), Integer.valueOf(this.prize_id), this.bg_url, this.bg_url_head, this.bg_url_body, super.buildUnknownFields());
        }

        public Builder has(Boolean r1) {
            this.has = r1.booleanValue();
            return this;
        }

        public Builder prize_id(Integer r1) {
            this.prize_id = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserCardBgRes> r0 = ProtoAdapter.newMessageAdapter(GetUserCardBgRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS = Boolean.FALSE;
        DEFAULT_PRIZE_ID = 0;
    }

    public GetUserCardBgRes(Result r9, Boolean r10, Integer r11, String r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetUserCardBgRes(Result r2, Boolean r3, Integer r4, String r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.has = r3;
        this.prize_id = r4;
        this.bg_url = r5;
        this.bg_url_head = r6;
        this.bg_url_body = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserCardBgRes) == true) goto L8;
        return false;
    L8:
        GetUserCardBgRes r6 = (GetUserCardBgRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.has, r6.has) == false) goto L23;
        if (Internal.equals(this.prize_id, r6.prize_id) == false) goto L23;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L23;
        if (Internal.equals(this.bg_url_head, r6.bg_url_head) == false) goto L23;
        if (Internal.equals(this.bg_url_body, r6.bg_url_body) == false) goto L23;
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
        Boolean r6 = this.has;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.prize_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.bg_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.bg_url_head;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.bg_url_body;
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
        r0.has = this.has.booleanValue();
        r0.prize_id = this.prize_id.intValue();
        r0.bg_url = this.bg_url;
        r0.bg_url_head = this.bg_url_head;
        r0.bg_url_body = this.bg_url_body;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
