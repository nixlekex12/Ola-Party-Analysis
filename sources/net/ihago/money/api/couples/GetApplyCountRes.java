package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetApplyCountRes extends AndroidMessage<GetApplyCountRes, Builder> {
    public static final ProtoAdapter<GetApplyCountRes> ADAPTER = null;
    public static final Parcelable.Creator<GetApplyCountRes> CREATOR = null;
    public static final String DEFAULT_APPLY_PAGE_URL = "";
    public static final String DEFAULT_MAIN_PAGE_URL = "";
    public static final Long DEFAULT_WAIT_HANDLE_APPLY_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String apply_page_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String main_page_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long wait_handle_apply_count;

    public static final class Builder extends Message.Builder<GetApplyCountRes, Builder> {
        public String apply_page_url;
        public String main_page_url;
        public Result result;
        public long wait_handle_apply_count;

        public Builder() {
        }

        public Builder apply_page_url(String r1) {
            this.apply_page_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetApplyCountRes build() {
            return new GetApplyCountRes(this.result, Long.valueOf(this.wait_handle_apply_count), this.apply_page_url, this.main_page_url, super.buildUnknownFields());
        }

        public Builder main_page_url(String r1) {
            this.main_page_url = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder wait_handle_apply_count(Long r3) {
            this.wait_handle_apply_count = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetApplyCountRes> r0 = ProtoAdapter.newMessageAdapter(GetApplyCountRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WAIT_HANDLE_APPLY_COUNT = 0L;
    }

    public GetApplyCountRes(Result r7, Long r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetApplyCountRes(Result r2, Long r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.wait_handle_apply_count = r3;
        this.apply_page_url = r4;
        this.main_page_url = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetApplyCountRes) == true) goto L8;
        return false;
    L8:
        GetApplyCountRes r6 = (GetApplyCountRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.wait_handle_apply_count, r6.wait_handle_apply_count) == false) goto L19;
        if (Internal.equals(this.apply_page_url, r6.apply_page_url) == false) goto L19;
        if (Internal.equals(this.main_page_url, r6.main_page_url) == false) goto L19;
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
        int r5 = (r1 + r4) * 37;
        Long r6 = this.wait_handle_apply_count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.apply_page_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.main_page_url;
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
        r0.wait_handle_apply_count = this.wait_handle_apply_count.longValue();
        r0.apply_page_url = this.apply_page_url;
        r0.main_page_url = this.main_page_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
