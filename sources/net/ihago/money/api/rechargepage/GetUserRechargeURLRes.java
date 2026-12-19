package net.ihago.money.api.rechargepage;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserRechargeURLRes extends AndroidMessage<GetUserRechargeURLRes, Builder> {
    public static final ProtoAdapter<GetUserRechargeURLRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserRechargeURLRes> CREATOR = null;
    public static final String DEFAULT_CRYSTAL_URL = "";
    public static final String DEFAULT_DIAMON_URL = "";
    public static final Boolean DEFAULT_IS_WHITE = null;
    public static final String DEFAULT_NOT_SHOW_REASON = "";
    public static final Long DEFAULT_REFRESH_CACHE_SECONDS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String crystal_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String diamon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_white;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String not_show_reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long refresh_cache_seconds;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetUserRechargeURLRes, Builder> {
        public String crystal_url;
        public String diamon_url;
        public boolean is_white;
        public String not_show_reason;
        public long refresh_cache_seconds;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserRechargeURLRes build() {
            return new GetUserRechargeURLRes(this.result, Boolean.valueOf(this.is_white), Long.valueOf(this.refresh_cache_seconds), this.not_show_reason, this.diamon_url, this.crystal_url, super.buildUnknownFields());
        }

        public Builder crystal_url(String r1) {
            this.crystal_url = r1;
            return this;
        }

        public Builder diamon_url(String r1) {
            this.diamon_url = r1;
            return this;
        }

        public Builder is_white(Boolean r1) {
            this.is_white = r1.booleanValue();
            return this;
        }

        public Builder not_show_reason(String r1) {
            this.not_show_reason = r1;
            return this;
        }

        public Builder refresh_cache_seconds(Long r3) {
            this.refresh_cache_seconds = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserRechargeURLRes> r0 = ProtoAdapter.newMessageAdapter(GetUserRechargeURLRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_WHITE = Boolean.FALSE;
        DEFAULT_REFRESH_CACHE_SECONDS = 0L;
    }

    public GetUserRechargeURLRes(Result r9, Boolean r10, Long r11, String r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetUserRechargeURLRes(Result r2, Boolean r3, Long r4, String r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.is_white = r3;
        this.refresh_cache_seconds = r4;
        this.not_show_reason = r5;
        this.diamon_url = r6;
        this.crystal_url = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserRechargeURLRes) == true) goto L8;
        return false;
    L8:
        GetUserRechargeURLRes r6 = (GetUserRechargeURLRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.is_white, r6.is_white) == false) goto L23;
        if (Internal.equals(this.refresh_cache_seconds, r6.refresh_cache_seconds) == false) goto L23;
        if (Internal.equals(this.not_show_reason, r6.not_show_reason) == false) goto L23;
        if (Internal.equals(this.diamon_url, r6.diamon_url) == false) goto L23;
        if (Internal.equals(this.crystal_url, r6.crystal_url) == false) goto L23;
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
        Boolean r6 = this.is_white;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.refresh_cache_seconds;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.not_show_reason;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.diamon_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.crystal_url;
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
        r0.is_white = this.is_white.booleanValue();
        r0.refresh_cache_seconds = this.refresh_cache_seconds.longValue();
        r0.not_show_reason = this.not_show_reason;
        r0.diamon_url = this.diamon_url;
        r0.crystal_url = this.crystal_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
