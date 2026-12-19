package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BackgroundExpand extends AndroidMessage<BackgroundExpand, Builder> {
    public static final ProtoAdapter<BackgroundExpand> ADAPTER = null;
    public static final Parcelable.Creator<BackgroundExpand> CREATOR = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.BackgroundOverlayAttrInfo#ADAPTER", tag = 4)
    public final BackgroundOverlayAttrInfo overlay_attr_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    @WireField(adapter = "net.ihago.channel.srv.mgr.BackgroundUserInfo#ADAPTER", tag = 2)
    public final BackgroundUserInfo user_info;

    public static final class Builder extends Message.Builder<BackgroundExpand, Builder> {
        public BackgroundOverlayAttrInfo overlay_attr_info;
        public int type;
        public BackgroundUserInfo user_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BackgroundExpand build() {
            return new BackgroundExpand(Integer.valueOf(this.type), this.user_info, this.overlay_attr_info, super.buildUnknownFields());
        }

        public Builder overlay_attr_info(BackgroundOverlayAttrInfo r1) {
            this.overlay_attr_info = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder user_info(BackgroundUserInfo r1) {
            this.user_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BackgroundExpand> r0 = ProtoAdapter.newMessageAdapter(BackgroundExpand.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
    }

    public BackgroundExpand(Integer r2, BackgroundUserInfo r3, BackgroundOverlayAttrInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BackgroundExpand(Integer r2, BackgroundUserInfo r3, BackgroundOverlayAttrInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.type = r2;
        this.user_info = r3;
        this.overlay_attr_info = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BackgroundExpand) == true) goto L8;
        return false;
    L8:
        BackgroundExpand r6 = (BackgroundExpand) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L17;
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L17;
        if (Internal.equals(this.overlay_attr_info, r6.overlay_attr_info) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        BackgroundUserInfo r6 = this.user_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        BackgroundOverlayAttrInfo r9 = this.overlay_attr_info;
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
        r0.type = this.type.intValue();
        r0.user_info = this.user_info;
        r0.overlay_attr_info = this.overlay_attr_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
