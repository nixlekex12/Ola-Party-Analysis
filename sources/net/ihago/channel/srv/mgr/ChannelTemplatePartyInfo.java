package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChannelTemplatePartyInfo extends AndroidMessage<ChannelTemplatePartyInfo, Builder> {
    public static final ProtoAdapter<ChannelTemplatePartyInfo> ADAPTER = null;
    public static final Parcelable.Creator<ChannelTemplatePartyInfo> CREATOR = null;
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_ROOM_NAME = "";
    public static final String DEFAULT_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String room_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String text;

    public static final class Builder extends Message.Builder<ChannelTemplatePartyInfo, Builder> {
        public String icon;
        public String room_name;
        public String text;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelTemplatePartyInfo build() {
            return new ChannelTemplatePartyInfo(this.icon, this.room_name, this.text, super.buildUnknownFields());
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder room_name(String r1) {
            this.room_name = r1;
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelTemplatePartyInfo> r0 = ProtoAdapter.newMessageAdapter(ChannelTemplatePartyInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ChannelTemplatePartyInfo(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ChannelTemplatePartyInfo(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.icon = r2;
        this.room_name = r3;
        this.text = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelTemplatePartyInfo) == true) goto L8;
        return false;
    L8:
        ChannelTemplatePartyInfo r6 = (ChannelTemplatePartyInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.icon, r6.icon) == false) goto L17;
        if (Internal.equals(this.room_name, r6.room_name) == false) goto L17;
        if (Internal.equals(this.text, r6.text) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.icon;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.room_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.text;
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
        r0.icon = this.icon;
        r0.room_name = this.room_name;
        r0.text = this.text;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
