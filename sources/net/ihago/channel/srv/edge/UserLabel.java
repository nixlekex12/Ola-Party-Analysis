package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserLabel extends AndroidMessage<UserLabel, Builder> {
    public static final ProtoAdapter<UserLabel> ADAPTER = null;
    public static final Parcelable.Creator<UserLabel> CREATOR = null;
    public static final Boolean DEFAULT_CAFE_SHOP = null;
    public static final Boolean DEFAULT_HIGH_DEVICE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 13)
    public final List<String> act_emoji;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean cafe_shop;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean high_device;

    public static final class Builder extends Message.Builder<UserLabel, Builder> {
        public List<String> act_emoji;
        public boolean cafe_shop;
        public boolean high_device;

        public Builder() {
            this.act_emoji = Internal.newMutableList();
        }

        public Builder act_emoji(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.act_emoji = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserLabel build() {
            return new UserLabel(Boolean.valueOf(this.high_device), Boolean.valueOf(this.cafe_shop), this.act_emoji, super.buildUnknownFields());
        }

        public Builder cafe_shop(Boolean r1) {
            this.cafe_shop = r1.booleanValue();
            return this;
        }

        public Builder high_device(Boolean r1) {
            this.high_device = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserLabel> r0 = ProtoAdapter.newMessageAdapter(UserLabel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_HIGH_DEVICE = r1;
        DEFAULT_CAFE_SHOP = r1;
    }

    public UserLabel(Boolean r2, Boolean r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UserLabel(Boolean r2, Boolean r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.high_device = r2;
        this.cafe_shop = r3;
        this.act_emoji = Internal.immutableCopyOf("act_emoji", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserLabel) == true) goto L8;
        return false;
    L8:
        UserLabel r6 = (UserLabel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.high_device, r6.high_device) == false) goto L17;
        if (Internal.equals(this.cafe_shop, r6.cafe_shop) == false) goto L17;
        if (this.act_emoji.equals(r6.act_emoji) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.high_device;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.cafe_shop;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.act_emoji.hashCode();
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
        r0.high_device = this.high_device.booleanValue();
        r0.cafe_shop = this.cafe_shop.booleanValue();
        r0.act_emoji = Internal.copyOf(this.act_emoji);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
