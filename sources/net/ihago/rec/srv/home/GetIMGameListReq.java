package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetIMGameListReq extends AndroidMessage<GetIMGameListReq, Builder> {
    public static final ProtoAdapter<GetIMGameListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetIMGameListReq> CREATOR = null;
    public static final ExpandPkgType DEFAULT_EXPANDPKG = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _expandPkg_value;

    @WireField(adapter = "net.ihago.rec.srv.home.ExpandPkgType#ADAPTER", tag = 1)
    public final ExpandPkgType expandPkg;

    public static final class Builder extends Message.Builder<GetIMGameListReq, Builder> {
        private int _expandPkg_value;
        public ExpandPkgType expandPkg;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._expandPkg_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetIMGameListReq build() {
            return new GetIMGameListReq(this.expandPkg, this._expandPkg_value, super.buildUnknownFields());
        }

        public Builder expandPkg(ExpandPkgType r2) {
            this.expandPkg = r2;
            if (r2 == ExpandPkgType.UNRECOGNIZED) goto L5;
            this._expandPkg_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<GetIMGameListReq> r0 = ProtoAdapter.newMessageAdapter(GetIMGameListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPANDPKG = ExpandPkgType.ExpNone;
    }

    public GetIMGameListReq(ExpandPkgType r2, int r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetIMGameListReq(ExpandPkgType r2, int r3, ByteString r4) {
        super(ADAPTER, r4);
        DEFAULT_EXPANDPKG.getValue();
        this.expandPkg = r2;
        this._expandPkg_value = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetIMGameListReq) == true) goto L8;
        return false;
    L8:
        GetIMGameListReq r6 = (GetIMGameListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.expandPkg, r6.expandPkg) == false) goto L15;
        if (Internal.equals(Integer.valueOf(this._expandPkg_value), Integer.valueOf(r6._expandPkg_value)) == false) goto L15;
        return true;
    }

    public final int getExpandPkgValue() {
        return this._expandPkg_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        ExpandPkgType r2 = this.expandPkg;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this._expandPkg_value;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.expandPkg = this.expandPkg;
        Builder.access$002(r0, this._expandPkg_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
