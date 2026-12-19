package net.ihago.ymicro.srv.gamemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PropItem extends AndroidMessage<PropItem, Builder> {
    public static final ProtoAdapter<PropItem> ADAPTER = null;
    public static final Parcelable.Creator<PropItem> CREATOR = null;
    public static final String DEFAULT_ANIM_URL = "";
    public static final Long DEFAULT_COMMODITY_ID = null;
    public static final Integer DEFAULT_COMMODITY_TYPE = null;
    public static final Long DEFAULT_COOLDOWN_DURATION = null;
    public static final String DEFAULT_ICON_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String anim_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long commodity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer commodity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long cooldown_duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> gids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String icon_url;

    public static final class Builder extends Message.Builder<PropItem, Builder> {
        public String anim_url;
        public long commodity_id;
        public int commodity_type;
        public long cooldown_duration;
        public List<String> gids;
        public String icon_url;

        public Builder() {
            this.gids = Internal.newMutableList();
        }

        public Builder anim_url(String r1) {
            this.anim_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PropItem build() {
            return new PropItem(Integer.valueOf(this.commodity_type), Long.valueOf(this.commodity_id), this.gids, Long.valueOf(this.cooldown_duration), this.icon_url, this.anim_url, super.buildUnknownFields());
        }

        public Builder commodity_id(Long r3) {
            this.commodity_id = r3.longValue();
            return this;
        }

        public Builder commodity_type(Integer r1) {
            this.commodity_type = r1.intValue();
            return this;
        }

        public Builder cooldown_duration(Long r3) {
            this.cooldown_duration = r3.longValue();
            return this;
        }

        public Builder gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gids = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PropItem> r0 = ProtoAdapter.newMessageAdapter(PropItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COMMODITY_TYPE = 0;
        DEFAULT_COMMODITY_ID = 0L;
        DEFAULT_COOLDOWN_DURATION = 0L;
    }

    public PropItem(Integer r9, Long r10, List<String> r11, Long r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public PropItem(Integer r2, Long r3, List<String> r4, Long r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.commodity_type = r2;
        this.commodity_id = r3;
        this.gids = Internal.immutableCopyOf("gids", r4);
        this.cooldown_duration = r5;
        this.icon_url = r6;
        this.anim_url = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PropItem) == true) goto L8;
        return false;
    L8:
        PropItem r6 = (PropItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L23;
        if (Internal.equals(this.commodity_id, r6.commodity_id) == false) goto L23;
        if (this.gids.equals(r6.gids) == false) goto L23;
        if (Internal.equals(this.cooldown_duration, r6.cooldown_duration) == false) goto L23;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L23;
        if (Internal.equals(this.anim_url, r6.anim_url) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.commodity_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.commodity_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.gids.hashCode()) * 37;
        Long r9 = this.cooldown_duration;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.icon_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.anim_url;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.commodity_type = this.commodity_type.intValue();
        r0.commodity_id = this.commodity_id.longValue();
        r0.gids = Internal.copyOf(this.gids);
        r0.cooldown_duration = this.cooldown_duration.longValue();
        r0.icon_url = this.icon_url;
        r0.anim_url = this.anim_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
