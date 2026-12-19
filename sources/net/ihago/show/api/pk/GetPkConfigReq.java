package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPkConfigReq extends AndroidMessage<GetPkConfigReq, Builder> {
    public static final ProtoAdapter<GetPkConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<GetPkConfigReq> CREATOR = null;
    public static final Boolean DEFAULT_CAROUSEL = null;
    public static final Integer DEFAULT_LIMIT = null;
    public static final Integer DEFAULT_OFFSET = null;
    public static final String DEFAULT_SEARCH = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean carousel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String search;

    public static final class Builder extends Message.Builder<GetPkConfigReq, Builder> {
        public boolean carousel;
        public int limit;
        public int offset;
        public String search;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPkConfigReq build() {
            return new GetPkConfigReq(Integer.valueOf(this.offset), Integer.valueOf(this.limit), this.search, Boolean.valueOf(this.carousel), super.buildUnknownFields());
        }

        public Builder carousel(Boolean r1) {
            this.carousel = r1.booleanValue();
            return this;
        }

        public Builder limit(Integer r1) {
            this.limit = r1.intValue();
            return this;
        }

        public Builder offset(Integer r1) {
            this.offset = r1.intValue();
            return this;
        }

        public Builder search(String r1) {
            this.search = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPkConfigReq> r0 = ProtoAdapter.newMessageAdapter(GetPkConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OFFSET = 0;
        DEFAULT_LIMIT = 0;
        DEFAULT_CAROUSEL = Boolean.FALSE;
    }

    public GetPkConfigReq(Integer r7, Integer r8, String r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetPkConfigReq(Integer r2, Integer r3, String r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.offset = r2;
        this.limit = r3;
        this.search = r4;
        this.carousel = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPkConfigReq) == true) goto L8;
        return false;
    L8:
        GetPkConfigReq r6 = (GetPkConfigReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.offset, r6.offset) == false) goto L19;
        if (Internal.equals(this.limit, r6.limit) == false) goto L19;
        if (Internal.equals(this.search, r6.search) == false) goto L19;
        if (Internal.equals(this.carousel, r6.carousel) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.offset;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.limit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.search;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.carousel;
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
        r0.offset = this.offset.intValue();
        r0.limit = this.limit.intValue();
        r0.search = this.search;
        r0.carousel = this.carousel.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
