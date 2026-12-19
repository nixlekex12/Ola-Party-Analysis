package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GrayConfig extends AndroidMessage<GrayConfig, Builder> {
    public static final ProtoAdapter<GrayConfig> ADAPTER = null;
    public static final Parcelable.Creator<GrayConfig> CREATOR = null;
    public static final String DEFAULT_GROUP = "";
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String Group;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String Name;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GrayConfig, Builder> {
        public String Group;
        public String Name;

        public Builder() {
        }

        public Builder Group(String r1) {
            this.Group = r1;
            return this;
        }

        public Builder Name(String r1) {
            this.Name = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GrayConfig build() {
            return new GrayConfig(this.Name, this.Group, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GrayConfig> r0 = ProtoAdapter.newMessageAdapter(GrayConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GrayConfig(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GrayConfig(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.Name = r2;
        this.Group = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GrayConfig) == true) goto L8;
        return false;
    L8:
        GrayConfig r6 = (GrayConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.Name, r6.Name) == false) goto L15;
        if (Internal.equals(this.Group, r6.Group) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.Name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.Group;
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
        r0.Name = this.Name;
        r0.Group = this.Group;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
