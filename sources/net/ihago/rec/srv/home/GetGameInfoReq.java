package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGameInfoReq extends AndroidMessage<GetGameInfoReq, Builder> {
    public static final ProtoAdapter<GetGameInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGameInfoReq> CREATOR = null;
    public static final ExpandPkgType DEFAULT_EXPANDPKG = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> GameIDs;
    private boolean __isDefaultInstance;
    private int _expandPkg_value;

    @WireField(adapter = "net.ihago.rec.srv.home.ExpandPkgType#ADAPTER", tag = 2)
    public final ExpandPkgType expandPkg;

    public static final class Builder extends Message.Builder<GetGameInfoReq, Builder> {
        public List<String> GameIDs;
        private int _expandPkg_value;
        public ExpandPkgType expandPkg;

        public Builder() {
            this.GameIDs = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._expandPkg_value = r1;
            return r1;
        }

        public Builder GameIDs(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.GameIDs = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameInfoReq build() {
            return new GetGameInfoReq(this.GameIDs, this.expandPkg, this._expandPkg_value, super.buildUnknownFields());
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
        ProtoAdapter<GetGameInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetGameInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPANDPKG = ExpandPkgType.ExpNone;
    }

    public GetGameInfoReq(List<String> r2, ExpandPkgType r3, int r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetGameInfoReq(List<String> r2, ExpandPkgType r3, int r4, ByteString r5) {
        super(ADAPTER, r5);
        this._expandPkg_value = DEFAULT_EXPANDPKG.getValue();
        this.GameIDs = Internal.immutableCopyOf("GameIDs", r2);
        this.expandPkg = r3;
        this._expandPkg_value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameInfoReq) == true) goto L8;
        return false;
    L8:
        GetGameInfoReq r6 = (GetGameInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.GameIDs.equals(r6.GameIDs) == false) goto L17;
        if (Internal.equals(this.expandPkg, r6.expandPkg) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._expandPkg_value), Integer.valueOf(r6._expandPkg_value)) == false) goto L17;
        return true;
    }

    public final int getExpandPkgValue() {
        return this._expandPkg_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.GameIDs.hashCode()) * 37;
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
        r0.GameIDs = Internal.copyOf(this.GameIDs);
        r0.expandPkg = this.expandPkg;
        Builder.access$002(r0, this._expandPkg_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
