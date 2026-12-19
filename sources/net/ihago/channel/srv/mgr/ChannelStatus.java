package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.PluginInfo;
import biz.SeatUser;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChannelStatus extends AndroidMessage<ChannelStatus, Builder> {
    public static final ProtoAdapter<ChannelStatus> ADAPTER = null;
    public static final Parcelable.Creator<ChannelStatus> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Integer DEFAULT_FAKE_NUM = null;
    public static final Integer DEFAULT_ONLINES = null;
    public static final Long DEFAULT_OWNER = null;
    public static final Integer DEFAULT_TOP_ONLINES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 3)
    public final PluginInfo current_plugin_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer fake_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer onlines;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long owner;

    @WireField(adapter = "biz.SeatUser#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<SeatUser> seat_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer top_onlines;

    public static final class Builder extends Message.Builder<ChannelStatus, Builder> {
        public String cid;
        public PluginInfo current_plugin_info;
        public int fake_num;
        public int onlines;
        public long owner;
        public List<SeatUser> seat_users;
        public int top_onlines;

        public Builder() {
            this.seat_users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelStatus build() {
            return new ChannelStatus(this.cid, Integer.valueOf(this.onlines), this.current_plugin_info, this.seat_users, Long.valueOf(this.owner), Integer.valueOf(this.top_onlines), Integer.valueOf(this.fake_num), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder current_plugin_info(PluginInfo r1) {
            this.current_plugin_info = r1;
            return this;
        }

        public Builder fake_num(Integer r1) {
            this.fake_num = r1.intValue();
            return this;
        }

        public Builder onlines(Integer r1) {
            this.onlines = r1.intValue();
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder seat_users(List<SeatUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.seat_users = r1;
            return this;
        }

        public Builder top_onlines(Integer r1) {
            this.top_onlines = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelStatus> r0 = ProtoAdapter.newMessageAdapter(ChannelStatus.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLINES = 0;
        DEFAULT_OWNER = 0L;
        DEFAULT_TOP_ONLINES = 0;
        DEFAULT_FAKE_NUM = 0;
    }

    public ChannelStatus(String r10, Integer r11, PluginInfo r12, List<SeatUser> r13, Long r14, Integer r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ChannelStatus(String r2, Integer r3, PluginInfo r4, List<SeatUser> r5, Long r6, Integer r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this.cid = r2;
        this.onlines = r3;
        this.current_plugin_info = r4;
        this.seat_users = Internal.immutableCopyOf("seat_users", r5);
        this.owner = r6;
        this.top_onlines = r7;
        this.fake_num = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelStatus) == true) goto L8;
        return false;
    L8:
        ChannelStatus r6 = (ChannelStatus) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L25;
        if (Internal.equals(this.onlines, r6.onlines) == false) goto L25;
        if (Internal.equals(this.current_plugin_info, r6.current_plugin_info) == false) goto L25;
        if (this.seat_users.equals(r6.seat_users) == false) goto L25;
        if (Internal.equals(this.owner, r6.owner) == false) goto L25;
        if (Internal.equals(this.top_onlines, r6.top_onlines) == false) goto L25;
        if (Internal.equals(this.fake_num, r6.fake_num) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.onlines;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        PluginInfo r9 = this.current_plugin_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.seat_users.hashCode()) * 37;
        Long r12 = this.owner;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.top_onlines;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.fake_num;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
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
        r0.onlines = this.onlines.intValue();
        r0.current_plugin_info = this.current_plugin_info;
        r0.seat_users = Internal.copyOf(this.seat_users);
        r0.owner = this.owner.longValue();
        r0.top_onlines = this.top_onlines.intValue();
        r0.fake_num = this.fake_num.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
