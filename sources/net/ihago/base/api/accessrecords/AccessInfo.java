package net.ihago.base.api.accessrecords;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AccessInfo extends AndroidMessage<AccessInfo, Builder> {
    public static final ProtoAdapter<AccessInfo> ADAPTER = null;
    public static final Parcelable.Creator<AccessInfo> CREATOR = null;
    public static final Long DEFAULT_ACCESS_TIME = null;
    public static final EPage DEFAULT_PAGE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _page_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long access_time;

    @WireField(adapter = "net.ihago.base.api.accessrecords.EPage#ADAPTER", tag = 2)
    public final EPage page;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 3)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<AccessInfo, Builder> {
        private int _page_value;
        public long access_time;
        public EPage page;
        public UserInfo user;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._page_value = r1;
            return r1;
        }

        public Builder access_time(Long r3) {
            this.access_time = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AccessInfo build() {
            return new AccessInfo(Long.valueOf(this.access_time), this.page, this._page_value, this.user, super.buildUnknownFields());
        }

        public Builder page(EPage r2) {
            this.page = r2;
            if (r2 == EPage.UNRECOGNIZED) goto L5;
            this._page_value = r2.getValue();
        L5:
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AccessInfo> r0 = ProtoAdapter.newMessageAdapter(AccessInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACCESS_TIME = 0L;
        DEFAULT_PAGE = EPage.kEPageOther;
    }

    public AccessInfo(Long r7, EPage r8, int r9, UserInfo r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AccessInfo(Long r2, EPage r3, int r4, UserInfo r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_PAGE.getValue();
        this.access_time = r2;
        this.page = r3;
        this._page_value = r4;
        this.user = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AccessInfo) == true) goto L8;
        return false;
    L8:
        AccessInfo r6 = (AccessInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.access_time, r6.access_time) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._page_value), Integer.valueOf(r6._page_value)) == false) goto L19;
        if (Internal.equals(this.user, r6.user) == false) goto L19;
        return true;
    }

    public final int getPageValue() {
        return this._page_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.access_time;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        EPage r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._page_value) * 37;
        UserInfo r9 = this.user;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.access_time = this.access_time.longValue();
        r0.page = this.page;
        Builder.access$002(r0, this._page_value);
        r0.user = this.user;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
