package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class CCuteInfo extends AndroidMessage<CCuteInfo, Builder> {
    public static final ProtoAdapter<CCuteInfo> ADAPTER = null;
    public static final Parcelable.Creator<CCuteInfo> CREATOR = null;
    public static final String DEFAULT_OVCID = "";
    public static final String DEFAULT_VCID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String ovcid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String vcid;

    public static final class Builder extends Message.Builder<CCuteInfo, Builder> {
        public String ovcid;
        public String vcid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public CCuteInfo build() {
            return new CCuteInfo(this.vcid, this.ovcid, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder ovcid(String r1) {
            this.ovcid = r1;
            return this;
        }

        public Builder vcid(String r1) {
            this.vcid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CCuteInfo> r0 = ProtoAdapter.newMessageAdapter(CCuteInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CCuteInfo(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CCuteInfo(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.vcid = r2;
        this.ovcid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CCuteInfo) == true) goto L8;
        return false;
    L8:
        CCuteInfo r6 = (CCuteInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.vcid, r6.vcid) == false) goto L15;
        if (Internal.equals(this.ovcid, r6.ovcid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.vcid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.ovcid;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.vcid = this.vcid;
        r0.ovcid = this.ovcid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
