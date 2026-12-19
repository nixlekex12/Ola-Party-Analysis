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
public final class NotifyLoadPlugin extends AndroidMessage<NotifyLoadPlugin, Builder> {
    public static final ProtoAdapter<NotifyLoadPlugin> ADAPTER = null;
    public static final Parcelable.Creator<NotifyLoadPlugin> CREATOR = null;
    public static final String DEFAULT_EXPIRE_GID = "";
    public static final Integer DEFAULT_REASON = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String expire_gid;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 1)
    public final PluginInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer reason;

    public static final class Builder extends Message.Builder<NotifyLoadPlugin, Builder> {
        public String expire_gid;
        public PluginInfo info;
        public int reason;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyLoadPlugin build() {
            return new NotifyLoadPlugin(this.info, Integer.valueOf(this.reason), this.expire_gid, super.buildUnknownFields());
        }

        public Builder expire_gid(String r1) {
            this.expire_gid = r1;
            return this;
        }

        public Builder info(PluginInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder reason(Integer r1) {
            this.reason = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyLoadPlugin> r0 = ProtoAdapter.newMessageAdapter(NotifyLoadPlugin.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REASON = 0;
    }

    public NotifyLoadPlugin(PluginInfo r2, Integer r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public NotifyLoadPlugin(PluginInfo r2, Integer r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.info = r2;
        this.reason = r3;
        this.expire_gid = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyLoadPlugin) == true) goto L8;
        return false;
    L8:
        NotifyLoadPlugin r6 = (NotifyLoadPlugin) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.info, r6.info) == false) goto L17;
        if (Internal.equals(this.reason, r6.reason) == false) goto L17;
        if (Internal.equals(this.expire_gid, r6.expire_gid) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        PluginInfo r2 = this.info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.reason;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.expire_gid;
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
        r0.info = this.info;
        r0.reason = this.reason.intValue();
        r0.expire_gid = this.expire_gid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
