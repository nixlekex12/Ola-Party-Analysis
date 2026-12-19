package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeRoomCard2DBaseConf extends AndroidMessage<ThemeRoomCard2DBaseConf, Builder> {
    public static final ProtoAdapter<ThemeRoomCard2DBaseConf> ADAPTER = null;
    public static final Parcelable.Creator<ThemeRoomCard2DBaseConf> CREATOR = null;
    public static final ThemeRoomCard2DAcquireWay DEFAULT_ACQUIRE_WAY = null;
    public static final Boolean DEFAULT_ENABLE_ALL_ROOMS = null;
    public static final ThemeRoomCard2DMicLayout DEFAULT_MIC_LAYOUT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _acquire_way_value;
    private int _mic_layout_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ThemeRoomCard2DAcquireWay#ADAPTER", tag = 3)
    public final ThemeRoomCard2DAcquireWay acquire_way;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean enable_all_rooms;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ThemeRoomCard2DMicLayout#ADAPTER", tag = 6)
    public final ThemeRoomCard2DMicLayout mic_layout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> pass_cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> regions;

    public static final class Builder extends Message.Builder<ThemeRoomCard2DBaseConf, Builder> {
        private int _acquire_way_value;
        private int _mic_layout_value;
        public ThemeRoomCard2DAcquireWay acquire_way;
        public List<String> country;
        public boolean enable_all_rooms;
        public ThemeRoomCard2DMicLayout mic_layout;
        public List<String> pass_cids;
        public List<String> regions;

        public Builder() {
            this.pass_cids = Internal.newMutableList();
            this.regions = Internal.newMutableList();
            this.country = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._acquire_way_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._mic_layout_value = r1;
            return r1;
        }

        public Builder acquire_way(ThemeRoomCard2DAcquireWay r2) {
            this.acquire_way = r2;
            if (r2 == ThemeRoomCard2DAcquireWay.UNRECOGNIZED) goto L5;
            this._acquire_way_value = r2.getValue();
        L5:
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeRoomCard2DBaseConf build() {
            return new ThemeRoomCard2DBaseConf(Boolean.valueOf(this.enable_all_rooms), this.pass_cids, this.acquire_way, this._acquire_way_value, this.regions, this.country, this.mic_layout, this._mic_layout_value, super.buildUnknownFields());
        }

        public Builder country(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.country = r1;
            return this;
        }

        public Builder enable_all_rooms(Boolean r1) {
            this.enable_all_rooms = r1.booleanValue();
            return this;
        }

        public Builder mic_layout(ThemeRoomCard2DMicLayout r2) {
            this.mic_layout = r2;
            if (r2 == ThemeRoomCard2DMicLayout.UNRECOGNIZED) goto L5;
            this._mic_layout_value = r2.getValue();
        L5:
            return this;
        }

        public Builder pass_cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.pass_cids = r1;
            return this;
        }

        public Builder regions(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.regions = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeRoomCard2DBaseConf> r0 = ProtoAdapter.newMessageAdapter(ThemeRoomCard2DBaseConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ENABLE_ALL_ROOMS = Boolean.FALSE;
        DEFAULT_ACQUIRE_WAY = ThemeRoomCard2DAcquireWay.ThemeRoomCard2DAcquireWayNone;
        DEFAULT_MIC_LAYOUT = ThemeRoomCard2DMicLayout.ThemeRoomCard2DMicLayoutNone;
    }

    public ThemeRoomCard2DBaseConf(Boolean r11, List<String> r12, ThemeRoomCard2DAcquireWay r13, int r14, List<String> r15, List<String> r16, ThemeRoomCard2DMicLayout r17, int r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public ThemeRoomCard2DBaseConf(Boolean r2, List<String> r3, ThemeRoomCard2DAcquireWay r4, int r5, List<String> r6, List<String> r7, ThemeRoomCard2DMicLayout r8, int r9, ByteString r10) {
        super(ADAPTER, r10);
        this._acquire_way_value = DEFAULT_ACQUIRE_WAY.getValue();
        this._mic_layout_value = DEFAULT_MIC_LAYOUT.getValue();
        this.enable_all_rooms = r2;
        this.pass_cids = Internal.immutableCopyOf("pass_cids", r3);
        this.acquire_way = r4;
        this._acquire_way_value = r5;
        this.regions = Internal.immutableCopyOf("regions", r6);
        this.country = Internal.immutableCopyOf("country", r7);
        this.mic_layout = r8;
        this._mic_layout_value = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeRoomCard2DBaseConf) == true) goto L8;
        return false;
    L8:
        ThemeRoomCard2DBaseConf r6 = (ThemeRoomCard2DBaseConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.enable_all_rooms, r6.enable_all_rooms) == false) goto L27;
        if (this.pass_cids.equals(r6.pass_cids) == false) goto L27;
        if (Internal.equals(this.acquire_way, r6.acquire_way) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._acquire_way_value), Integer.valueOf(r6._acquire_way_value)) == false) goto L27;
        if (this.regions.equals(r6.regions) == false) goto L27;
        if (this.country.equals(r6.country) == false) goto L27;
        if (Internal.equals(this.mic_layout, r6.mic_layout) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._mic_layout_value), Integer.valueOf(r6._mic_layout_value)) == false) goto L27;
        return true;
    }

    public final int getAcquire_wayValue() {
        return this._acquire_way_value;
    }

    public final int getMic_layoutValue() {
        return this._mic_layout_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.enable_all_rooms;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.pass_cids.hashCode()) * 37;
        ThemeRoomCard2DAcquireWay r6 = this.acquire_way;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((((r5 + r7) * 37) + this._acquire_way_value) * 37) + this.regions.hashCode()) * 37) + this.country.hashCode()) * 37;
        ThemeRoomCard2DMicLayout r9 = this.mic_layout;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this._mic_layout_value;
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
        r0.enable_all_rooms = this.enable_all_rooms.booleanValue();
        r0.pass_cids = Internal.copyOf(this.pass_cids);
        r0.acquire_way = this.acquire_way;
        Builder.access$002(r0, this._acquire_way_value);
        r0.regions = Internal.copyOf(this.regions);
        r0.country = Internal.copyOf(this.country);
        r0.mic_layout = this.mic_layout;
        Builder.access$102(r0, this._mic_layout_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
