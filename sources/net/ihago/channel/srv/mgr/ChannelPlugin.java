package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.PluginInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChannelPlugin extends AndroidMessage<ChannelPlugin, Builder> {
    public static final ProtoAdapter<ChannelPlugin> ADAPTER = null;
    public static final Parcelable.Creator<ChannelPlugin> CREATOR = null;
    public static final String DEFAULT_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 2)
    public final PluginInfo plugin_info;

    public static final class Builder extends Message.Builder<ChannelPlugin, Builder> {
        public String cid;
        public PluginInfo plugin_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelPlugin build() {
            return new ChannelPlugin(this.cid, this.plugin_info, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder plugin_info(PluginInfo r1) {
            this.plugin_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelPlugin> r0 = ProtoAdapter.newMessageAdapter(ChannelPlugin.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ChannelPlugin(String r2, PluginInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ChannelPlugin(String r2, PluginInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cid = r2;
        this.plugin_info = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelPlugin) == true) goto L8;
        return false;
    L8:
        ChannelPlugin r6 = (ChannelPlugin) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L15;
        if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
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
        r0.cid = this.cid;
        r0.plugin_info = this.plugin_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
