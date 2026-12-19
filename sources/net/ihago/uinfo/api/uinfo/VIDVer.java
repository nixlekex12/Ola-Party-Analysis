package net.ihago.uinfo.api.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class VIDVer extends AndroidMessage<VIDVer, Builder> {
    public static final ProtoAdapter<VIDVer> ADAPTER = null;
    public static final Parcelable.Creator<VIDVer> CREATOR = null;
    public static final Long DEFAULT_VER = null;
    public static final Long DEFAULT_VID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long ver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long vid;

    public static final class Builder extends Message.Builder<VIDVer, Builder> {
        public long ver;
        public long vid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public VIDVer build() {
            return new VIDVer(Long.valueOf(this.vid), Long.valueOf(this.ver), super.buildUnknownFields());
        }

        public Builder ver(Long r3) {
            this.ver = r3.longValue();
            return this;
        }

        public Builder vid(Long r3) {
            this.vid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<VIDVer> r0 = ProtoAdapter.newMessageAdapter(VIDVer.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VID = 0L;
        DEFAULT_VER = 0L;
    }

    public VIDVer(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public VIDVer(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.vid = r2;
        this.ver = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof VIDVer) == true) goto L8;
        return false;
    L8:
        VIDVer r6 = (VIDVer) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.vid, r6.vid) == false) goto L15;
        if (Internal.equals(this.ver, r6.ver) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.vid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.ver;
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
        r0.vid = this.vid.longValue();
        r0.ver = this.ver.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
