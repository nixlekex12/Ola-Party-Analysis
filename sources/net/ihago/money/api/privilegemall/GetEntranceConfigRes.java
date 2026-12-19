package net.ihago.money.api.privilegemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntranceConfigRes extends AndroidMessage<GetEntranceConfigRes, Builder> {
    public static final ProtoAdapter<GetEntranceConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetEntranceConfigRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS = null;
    public static final Boolean DEFAULT_HAS_RED_POINT = null;
    public static final String DEFAULT_ICON_URL = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_LATEST_UPLOAD_TS = null;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean has;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean has_red_point;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long latest_upload_ts;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String title;

    public static final class Builder extends Message.Builder<GetEntranceConfigRes, Builder> {
        public boolean has;
        public boolean has_red_point;
        public String icon_url;
        public String jump_url;
        public long latest_upload_ts;
        public Result result;
        public String title;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntranceConfigRes build() {
            return new GetEntranceConfigRes(this.result, Boolean.valueOf(this.has), this.title, this.icon_url, this.jump_url, Boolean.valueOf(this.has_red_point), Long.valueOf(this.latest_upload_ts), super.buildUnknownFields());
        }

        public Builder has(Boolean r1) {
            this.has = r1.booleanValue();
            return this;
        }

        public Builder has_red_point(Boolean r1) {
            this.has_red_point = r1.booleanValue();
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder latest_upload_ts(Long r3) {
            this.latest_upload_ts = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntranceConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetEntranceConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_HAS = r1;
        DEFAULT_HAS_RED_POINT = r1;
        DEFAULT_LATEST_UPLOAD_TS = 0L;
    }

    public GetEntranceConfigRes(Result r10, Boolean r11, String r12, String r13, String r14, Boolean r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetEntranceConfigRes(Result r2, Boolean r3, String r4, String r5, String r6, Boolean r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.has = r3;
        this.title = r4;
        this.icon_url = r5;
        this.jump_url = r6;
        this.has_red_point = r7;
        this.latest_upload_ts = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntranceConfigRes) == true) goto L8;
        return false;
    L8:
        GetEntranceConfigRes r6 = (GetEntranceConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.has, r6.has) == false) goto L25;
        if (Internal.equals(this.title, r6.title) == false) goto L25;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L25;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L25;
        if (Internal.equals(this.has_red_point, r6.has_red_point) == false) goto L25;
        if (Internal.equals(this.latest_upload_ts, r6.latest_upload_ts) == false) goto L25;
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
        Boolean r6 = this.has;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.title;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.icon_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.jump_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.has_red_point;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.latest_upload_ts;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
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
        r0.has = this.has.booleanValue();
        r0.title = this.title;
        r0.icon_url = this.icon_url;
        r0.jump_url = this.jump_url;
        r0.has_red_point = this.has_red_point.booleanValue();
        r0.latest_upload_ts = this.latest_upload_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
