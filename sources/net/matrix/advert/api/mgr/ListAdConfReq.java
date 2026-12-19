package net.matrix.advert.api.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListAdConfReq extends AndroidMessage<ListAdConfReq, Builder> {
    public static final ProtoAdapter<ListAdConfReq> ADAPTER = null;
    public static final Parcelable.Creator<ListAdConfReq> CREATOR = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.matrix.advert.api.mgr.LocationConfVer#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<LocationConfVer> id_ver;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long version;

    public static final class Builder extends Message.Builder<ListAdConfReq, Builder> {
        public List<LocationConfVer> id_ver;
        public Page page;
        public long version;

        public Builder() {
            this.id_ver = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListAdConfReq build() {
            return new ListAdConfReq(this.id_ver, this.page, Long.valueOf(this.version), super.buildUnknownFields());
        }

        public Builder id_ver(List<LocationConfVer> r1) {
            Internal.checkElementsNotNull(r1);
            this.id_ver = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ListAdConfReq> r0 = ProtoAdapter.newMessageAdapter(ListAdConfReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VERSION = 0L;
    }

    public ListAdConfReq(List<LocationConfVer> r2, Page r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ListAdConfReq(List<LocationConfVer> r2, Page r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.id_ver = Internal.immutableCopyOf("id_ver", r2);
        this.page = r3;
        this.version = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListAdConfReq) == true) goto L8;
        return false;
    L8:
        ListAdConfReq r6 = (ListAdConfReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.id_ver.equals(r6.id_ver) == false) goto L17;
        if (Internal.equals(this.page, r6.page) == false) goto L17;
        if (Internal.equals(this.version, r6.version) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.id_ver.hashCode()) * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.version;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.id_ver = Internal.copyOf(this.id_ver);
        r0.page = this.page;
        r0.version = this.version.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
