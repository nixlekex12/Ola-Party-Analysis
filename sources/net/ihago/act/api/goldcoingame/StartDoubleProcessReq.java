package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class StartDoubleProcessReq extends AndroidMessage<StartDoubleProcessReq, Builder> {
    public static final ProtoAdapter<StartDoubleProcessReq> ADAPTER = null;
    public static final Parcelable.Creator<StartDoubleProcessReq> CREATOR = null;
    public static final GoldCoinDoubleVersion DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _version_value;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> uids;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GoldCoinDoubleVersion#ADAPTER", tag = 3)
    public final GoldCoinDoubleVersion version;

    public static final class Builder extends Message.Builder<StartDoubleProcessReq, Builder> {
        private int _version_value;
        public BaseReq base;
        public List<Long> uids;
        public GoldCoinDoubleVersion version;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._version_value = r1;
            return r1;
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StartDoubleProcessReq build() {
            return new StartDoubleProcessReq(this.base, this.uids, this.version, this._version_value, super.buildUnknownFields());
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }

        public Builder version(GoldCoinDoubleVersion r2) {
            this.version = r2;
            if (r2 == GoldCoinDoubleVersion.UNRECOGNIZED) goto L5;
            this._version_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<StartDoubleProcessReq> r0 = ProtoAdapter.newMessageAdapter(StartDoubleProcessReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VERSION = GoldCoinDoubleVersion.kOrigin;
    }

    public StartDoubleProcessReq(BaseReq r7, List<Long> r8, GoldCoinDoubleVersion r9, int r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public StartDoubleProcessReq(BaseReq r2, List<Long> r3, GoldCoinDoubleVersion r4, int r5, ByteString r6) {
        super(ADAPTER, r6);
        this._version_value = DEFAULT_VERSION.getValue();
        this.base = r2;
        this.uids = Internal.immutableCopyOf("uids", r3);
        this.version = r4;
        this._version_value = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StartDoubleProcessReq) == true) goto L8;
        return false;
    L8:
        StartDoubleProcessReq r6 = (StartDoubleProcessReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L19;
        if (this.uids.equals(r6.uids) == false) goto L19;
        if (Internal.equals(this.version, r6.version) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._version_value), Integer.valueOf(r6._version_value)) == false) goto L19;
        return true;
    }

    public final int getVersionValue() {
        return this._version_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.uids.hashCode()) * 37;
        GoldCoinDoubleVersion r6 = this.version;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this._version_value;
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
        r0.base = this.base;
        r0.uids = Internal.copyOf(this.uids);
        r0.version = this.version;
        Builder.access$002(r0, this._version_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
