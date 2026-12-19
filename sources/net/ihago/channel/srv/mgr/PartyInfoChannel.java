package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import biz.PluginInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PartyInfoChannel extends AndroidMessage<PartyInfoChannel, Builder> {
    public static final ProtoAdapter<PartyInfoChannel> ADAPTER = null;
    public static final Parcelable.Creator<PartyInfoChannel> CREATOR = null;
    public static final Integer DEFAULT_ONLINES = null;
    public static final Long DEFAULT_ROOM_SHOW_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 1)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer onlines;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 2)
    public final PluginInfo plugin_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long room_show_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> show_uids;

    public static final class Builder extends Message.Builder<PartyInfoChannel, Builder> {
        public CInfo cinfo;
        public int onlines;
        public PluginInfo plugin_info;
        public long room_show_uid;
        public List<Long> show_uids;

        public Builder() {
            this.show_uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PartyInfoChannel build() {
            return new PartyInfoChannel(this.cinfo, this.plugin_info, Integer.valueOf(this.onlines), this.show_uids, Long.valueOf(this.room_show_uid), super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder onlines(Integer r1) {
            this.onlines = r1.intValue();
            return this;
        }

        public Builder plugin_info(PluginInfo r1) {
            this.plugin_info = r1;
            return this;
        }

        public Builder room_show_uid(Long r3) {
            this.room_show_uid = r3.longValue();
            return this;
        }

        public Builder show_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.show_uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PartyInfoChannel> r0 = ProtoAdapter.newMessageAdapter(PartyInfoChannel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLINES = 0;
        DEFAULT_ROOM_SHOW_UID = 0L;
    }

    public PartyInfoChannel(CInfo r8, PluginInfo r9, Integer r10, List<Long> r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PartyInfoChannel(CInfo r2, PluginInfo r3, Integer r4, List<Long> r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cinfo = r2;
        this.plugin_info = r3;
        this.onlines = r4;
        this.show_uids = Internal.immutableCopyOf("show_uids", r5);
        this.room_show_uid = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PartyInfoChannel) == true) goto L8;
        return false;
    L8:
        PartyInfoChannel r6 = (PartyInfoChannel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L21;
        if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L21;
        if (Internal.equals(this.onlines, r6.onlines) == false) goto L21;
        if (this.show_uids.equals(r6.show_uids) == false) goto L21;
        if (Internal.equals(this.room_show_uid, r6.room_show_uid) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        CInfo r2 = this.cinfo;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PluginInfo r6 = this.plugin_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.onlines;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.show_uids.hashCode()) * 37;
        Long r12 = this.room_show_uid;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cinfo = this.cinfo;
        r0.plugin_info = this.plugin_info;
        r0.onlines = this.onlines.intValue();
        r0.show_uids = Internal.copyOf(this.show_uids);
        r0.room_show_uid = this.room_show_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
