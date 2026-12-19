package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.PluginInfo;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyChannelRoomPartyEntry extends AndroidMessage<NotifyChannelRoomPartyEntry, Builder> {
    public static final ProtoAdapter<NotifyChannelRoomPartyEntry> ADAPTER = null;
    public static final Parcelable.Creator<NotifyChannelRoomPartyEntry> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 2)
    public final PluginInfo plugin_info;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user_info;

    public static final class Builder extends Message.Builder<NotifyChannelRoomPartyEntry, Builder> {
        public PluginInfo plugin_info;
        public UserInfo user_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyChannelRoomPartyEntry build() {
            return new NotifyChannelRoomPartyEntry(this.user_info, this.plugin_info, super.buildUnknownFields());
        }

        public Builder plugin_info(PluginInfo r1) {
            this.plugin_info = r1;
            return this;
        }

        public Builder user_info(UserInfo r1) {
            this.user_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyChannelRoomPartyEntry> r0 = ProtoAdapter.newMessageAdapter(NotifyChannelRoomPartyEntry.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NotifyChannelRoomPartyEntry(UserInfo r2, PluginInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public NotifyChannelRoomPartyEntry(UserInfo r2, PluginInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.user_info = r2;
        this.plugin_info = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyChannelRoomPartyEntry) == true) goto L8;
        return false;
    L8:
        NotifyChannelRoomPartyEntry r6 = (NotifyChannelRoomPartyEntry) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L15;
        if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PluginInfo r6 = this.plugin_info;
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
        r0.user_info = this.user_info;
        r0.plugin_info = this.plugin_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
