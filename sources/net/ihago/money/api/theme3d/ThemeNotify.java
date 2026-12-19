package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeNotify extends AndroidMessage<ThemeNotify, Builder> {
    public static final ProtoAdapter<ThemeNotify> ADAPTER = null;
    public static final Parcelable.Creator<ThemeNotify> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.theme3d.UpgradeNotify#ADAPTER", tag = 11)
    public final UpgradeNotify end;

    @WireField(adapter = "net.ihago.money.api.theme3d.FurLvOutShowNotify#ADAPTER", tag = 13)
    public final FurLvOutShowNotify fur_lv_out_show_change;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.theme3d.RoomLvChangeNotify#ADAPTER", tag = 12)
    public final RoomLvChangeNotify lv_change;

    @WireField(adapter = "net.ihago.money.api.theme3d.UpgradeNotify#ADAPTER", tag = 10)
    public final UpgradeNotify start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<ThemeNotify, Builder> {
        public UpgradeNotify end;
        public FurLvOutShowNotify fur_lv_out_show_change;
        public Header header;
        public RoomLvChangeNotify lv_change;
        public UpgradeNotify start;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeNotify build() {
            return new ThemeNotify(this.header, Integer.valueOf(this.uri), this.start, this.end, this.lv_change, this.fur_lv_out_show_change, super.buildUnknownFields());
        }

        public Builder end(UpgradeNotify r1) {
            this.end = r1;
            return this;
        }

        public Builder fur_lv_out_show_change(FurLvOutShowNotify r1) {
            this.fur_lv_out_show_change = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder lv_change(RoomLvChangeNotify r1) {
            this.lv_change = r1;
            return this;
        }

        public Builder start(UpgradeNotify r1) {
            this.start = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeNotify> r0 = ProtoAdapter.newMessageAdapter(ThemeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public ThemeNotify(Header r9, Integer r10, UpgradeNotify r11, UpgradeNotify r12, RoomLvChangeNotify r13, FurLvOutShowNotify r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ThemeNotify(Header r2, Integer r3, UpgradeNotify r4, UpgradeNotify r5, RoomLvChangeNotify r6, FurLvOutShowNotify r7, ByteString r8) {
        super(ADAPTER, r8);
        this.header = r2;
        this.uri = r3;
        this.start = r4;
        this.end = r5;
        this.lv_change = r6;
        this.fur_lv_out_show_change = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeNotify) == true) goto L8;
        return false;
    L8:
        ThemeNotify r6 = (ThemeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.uri, r6.uri) == false) goto L23;
        if (Internal.equals(this.start, r6.start) == false) goto L23;
        if (Internal.equals(this.end, r6.end) == false) goto L23;
        if (Internal.equals(this.lv_change, r6.lv_change) == false) goto L23;
        if (Internal.equals(this.fur_lv_out_show_change, r6.fur_lv_out_show_change) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        UpgradeNotify r9 = this.start;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        UpgradeNotify r12 = this.end;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        RoomLvChangeNotify r15 = this.lv_change;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        FurLvOutShowNotify r18 = this.fur_lv_out_show_change;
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
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.start = this.start;
        r0.end = this.end;
        r0.lv_change = this.lv_change;
        r0.fur_lv_out_show_change = this.fur_lv_out_show_change;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
