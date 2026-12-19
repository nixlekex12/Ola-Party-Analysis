package net.ihago.money.api.broadcast;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SvgaBroadCastWithPluginType extends AndroidMessage<SvgaBroadCastWithPluginType, Builder> {
    public static final ProtoAdapter<SvgaBroadCastWithPluginType> ADAPTER = null;
    public static final Parcelable.Creator<SvgaBroadCastWithPluginType> CREATOR = null;
    public static final String DEFAULT_BROADCAST_ID = "";
    public static final Integer DEFAULT_BROADCAST_TYPE = null;
    public static final Integer DEFAULT_BROADCAST_VALUE = null;
    public static final Long DEFAULT_SEQ_ID = null;
    public static final String DEFAULT_SNAME = "";
    public static final String DEFAULT_SVGA_URL = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.broadcast.BroadJump#ADAPTER", tag = 9)
    public final BroadJump broad_jump;

    @WireField(adapter = "net.ihago.money.api.broadcast.BroadSvga#ADAPTER", tag = 12)
    public final BroadSvga broad_svga;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String broadcast_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer broadcast_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer broadcast_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final Map<String, String> expand;

    @WireField(adapter = "net.ihago.money.api.broadcast.ReplaceKeyValue#ADAPTER", label = WireField.Label.REPEATED, tag = 8)
    public final List<ReplaceKeyValue> key_values;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 20)
    public final List<Integer> show_plugin_types;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String sname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String svga_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    public static final class Builder extends Message.Builder<SvgaBroadCastWithPluginType, Builder> {
        public BroadJump broad_jump;
        public BroadSvga broad_svga;
        public String broadcast_id;
        public int broadcast_type;
        public int broadcast_value;
        public Map<String, String> expand;
        public List<ReplaceKeyValue> key_values;
        public long seq_id;
        public List<Integer> show_plugin_types;
        public String sname;
        public String svga_url;
        public long uid;

        public Builder() {
            this.key_values = Internal.newMutableList();
            this.expand = Internal.newMutableMap();
            this.show_plugin_types = Internal.newMutableList();
        }

        public Builder broad_jump(BroadJump r1) {
            this.broad_jump = r1;
            return this;
        }

        public Builder broad_svga(BroadSvga r1) {
            this.broad_svga = r1;
            return this;
        }

        public Builder broadcast_id(String r1) {
            this.broadcast_id = r1;
            return this;
        }

        public Builder broadcast_type(Integer r1) {
            this.broadcast_type = r1.intValue();
            return this;
        }

        public Builder broadcast_value(Integer r1) {
            this.broadcast_value = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SvgaBroadCastWithPluginType build() {
            return new SvgaBroadCastWithPluginType(this.sname, Long.valueOf(this.seq_id), Long.valueOf(this.uid), this.broadcast_id, Integer.valueOf(this.broadcast_value), Integer.valueOf(this.broadcast_type), this.svga_url, this.key_values, this.broad_jump, this.expand, this.broad_svga, this.show_plugin_types, super.buildUnknownFields());
        }

        public Builder expand(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.expand = r1;
            return this;
        }

        public Builder key_values(List<ReplaceKeyValue> r1) {
            Internal.checkElementsNotNull(r1);
            this.key_values = r1;
            return this;
        }

        public Builder seq_id(Long r3) {
            this.seq_id = r3.longValue();
            return this;
        }

        public Builder show_plugin_types(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.show_plugin_types = r1;
            return this;
        }

        public Builder sname(String r1) {
            this.sname = r1;
            return this;
        }

        public Builder svga_url(String r1) {
            this.svga_url = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SvgaBroadCastWithPluginType> r0 = ProtoAdapter.newMessageAdapter(SvgaBroadCastWithPluginType.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQ_ID = 0L;
        DEFAULT_UID = 0L;
        DEFAULT_BROADCAST_VALUE = 0;
        DEFAULT_BROADCAST_TYPE = 0;
    }

    public SvgaBroadCastWithPluginType(String r15, Long r16, Long r17, String r18, Integer r19, Integer r20, String r21, List<ReplaceKeyValue> r22, BroadJump r23, Map<String, String> r24, BroadSvga r25, List<Integer> r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public SvgaBroadCastWithPluginType(String r2, Long r3, Long r4, String r5, Integer r6, Integer r7, String r8, List<ReplaceKeyValue> r9, BroadJump r10, Map<String, String> r11, BroadSvga r12, List<Integer> r13, ByteString r14) {
        super(ADAPTER, r14);
        this.sname = r2;
        this.seq_id = r3;
        this.uid = r4;
        this.broadcast_id = r5;
        this.broadcast_value = r6;
        this.broadcast_type = r7;
        this.svga_url = r8;
        this.key_values = Internal.immutableCopyOf("key_values", r9);
        this.broad_jump = r10;
        this.expand = Internal.immutableCopyOf("expand", r11);
        this.broad_svga = r12;
        this.show_plugin_types = Internal.immutableCopyOf("show_plugin_types", r13);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SvgaBroadCastWithPluginType) == true) goto L8;
        return false;
    L8:
        SvgaBroadCastWithPluginType r6 = (SvgaBroadCastWithPluginType) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.sname, r6.sname) == false) goto L35;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L35;
        if (Internal.equals(this.uid, r6.uid) == false) goto L35;
        if (Internal.equals(this.broadcast_id, r6.broadcast_id) == false) goto L35;
        if (Internal.equals(this.broadcast_value, r6.broadcast_value) == false) goto L35;
        if (Internal.equals(this.broadcast_type, r6.broadcast_type) == false) goto L35;
        if (Internal.equals(this.svga_url, r6.svga_url) == false) goto L35;
        if (this.key_values.equals(r6.key_values) == false) goto L35;
        if (Internal.equals(this.broad_jump, r6.broad_jump) == false) goto L35;
        if (this.expand.equals(r6.expand) == false) goto L35;
        if (Internal.equals(this.broad_svga, r6.broad_svga) == false) goto L35;
        if (this.show_plugin_types.equals(r6.show_plugin_types) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.sname;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.seq_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.broadcast_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.broadcast_value;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.broadcast_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.svga_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.key_values.hashCode()) * 37;
        BroadJump r24 = this.broad_jump;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this.expand.hashCode()) * 37;
        BroadSvga r27 = this.broad_svga;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = ((r26 + r3) * 37) + this.show_plugin_types.hashCode();
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sname = this.sname;
        r0.seq_id = this.seq_id.longValue();
        r0.uid = this.uid.longValue();
        r0.broadcast_id = this.broadcast_id;
        r0.broadcast_value = this.broadcast_value.intValue();
        r0.broadcast_type = this.broadcast_type.intValue();
        r0.svga_url = this.svga_url;
        r0.key_values = Internal.copyOf(this.key_values);
        r0.broad_jump = this.broad_jump;
        r0.expand = Internal.copyOf(this.expand);
        r0.broad_svga = this.broad_svga;
        r0.show_plugin_types = Internal.copyOf(this.show_plugin_types);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
