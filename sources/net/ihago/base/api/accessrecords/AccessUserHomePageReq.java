package net.ihago.base.api.accessrecords;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AccessUserHomePageReq extends AndroidMessage<AccessUserHomePageReq, Builder> {
    public static final ProtoAdapter<AccessUserHomePageReq> ADAPTER = null;
    public static final Parcelable.Creator<AccessUserHomePageReq> CREATOR = null;
    public static final EPage DEFAULT_PAGE = null;
    public static final Long DEFAULT_VISIT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _page_value;

    @WireField(adapter = "net.ihago.base.api.accessrecords.EPage#ADAPTER", tag = 2)
    public final EPage page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long visit_uid;

    public static final class Builder extends Message.Builder<AccessUserHomePageReq, Builder> {
        private int _page_value;
        public EPage page;
        public long visit_uid;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._page_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AccessUserHomePageReq build() {
            return new AccessUserHomePageReq(Long.valueOf(this.visit_uid), this.page, this._page_value, super.buildUnknownFields());
        }

        public Builder page(EPage r2) {
            this.page = r2;
            if (r2 == EPage.UNRECOGNIZED) goto L5;
            this._page_value = r2.getValue();
        L5:
            return this;
        }

        public Builder visit_uid(Long r3) {
            this.visit_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AccessUserHomePageReq> r0 = ProtoAdapter.newMessageAdapter(AccessUserHomePageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VISIT_UID = 0L;
        DEFAULT_PAGE = EPage.kEPageOther;
    }

    public AccessUserHomePageReq(Long r2, EPage r3, int r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AccessUserHomePageReq(Long r2, EPage r3, int r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_PAGE.getValue();
        this.visit_uid = r2;
        this.page = r3;
        this._page_value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AccessUserHomePageReq) == true) goto L8;
        return false;
    L8:
        AccessUserHomePageReq r6 = (AccessUserHomePageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.visit_uid, r6.visit_uid) == false) goto L17;
        if (Internal.equals(this.page, r6.page) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._page_value), Integer.valueOf(r6._page_value)) == false) goto L17;
        return true;
    }

    public final int getPageValue() {
        return this._page_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.visit_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        EPage r6 = this.page;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this._page_value;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.visit_uid = this.visit_uid.longValue();
        r0.page = this.page;
        Builder.access$002(r0, this._page_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
