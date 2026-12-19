package net.matrix.money.api.adreward;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetViewsByLocationRes extends AndroidMessage<GetViewsByLocationRes, Builder> {
    public static final ProtoAdapter<GetViewsByLocationRes> ADAPTER = null;
    public static final Parcelable.Creator<GetViewsByLocationRes> CREATOR = null;
    public static final String DEFAULT_HISTORY_URL = "";
    public static final Long DEFAULT_VIEWS = null;
    public static final Long DEFAULT_VIEW_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String history_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long view_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long views;

    public static final class Builder extends Message.Builder<GetViewsByLocationRes, Builder> {
        public String history_url;
        public Result result;
        public long view_limit;
        public long views;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetViewsByLocationRes build() {
            return new GetViewsByLocationRes(this.result, Long.valueOf(this.views), Long.valueOf(this.view_limit), this.history_url, super.buildUnknownFields());
        }

        public Builder history_url(String r1) {
            this.history_url = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder view_limit(Long r3) {
            this.view_limit = r3.longValue();
            return this;
        }

        public Builder views(Long r3) {
            this.views = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetViewsByLocationRes> r0 = ProtoAdapter.newMessageAdapter(GetViewsByLocationRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VIEWS = 0L;
        DEFAULT_VIEW_LIMIT = 0L;
    }

    public GetViewsByLocationRes(Result r7, Long r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetViewsByLocationRes(Result r2, Long r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.views = r3;
        this.view_limit = r4;
        this.history_url = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetViewsByLocationRes) == true) goto L8;
        return false;
    L8:
        GetViewsByLocationRes r6 = (GetViewsByLocationRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.views, r6.views) == false) goto L19;
        if (Internal.equals(this.view_limit, r6.view_limit) == false) goto L19;
        if (Internal.equals(this.history_url, r6.history_url) == false) goto L19;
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
        Long r6 = this.views;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.view_limit;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.history_url;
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
        r0.views = this.views.longValue();
        r0.view_limit = this.view_limit.longValue();
        r0.history_url = this.history_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
