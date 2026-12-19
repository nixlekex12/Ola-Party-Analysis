package net.ihago.money.api.noble;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NobleConf extends AndroidMessage<NobleConf, Builder> {
    public static final ProtoAdapter<NobleConf> ADAPTER = null;
    public static final Parcelable.Creator<NobleConf> CREATOR = null;
    public static final String DEFAULT_NOBLE_ICON = "";
    public static final String DEFAULT_NOBLE_NAME = "";
    public static final NobleType DEFAULT_NOBLE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _noble_type_value;

    @WireField(adapter = "net.ihago.money.api.noble.PriceConf#ADAPTER", tag = 3)
    public final PriceConf buy_info;

    @WireField(adapter = "net.ihago.money.api.noble.NobleIcon#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<NobleIcon> icons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String noble_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String noble_name;

    @WireField(adapter = "net.ihago.money.api.noble.NobleType#ADAPTER", tag = 1)
    public final NobleType noble_type;

    @WireField(adapter = "net.ihago.money.api.noble.PriceConf#ADAPTER", tag = 4)
    public final PriceConf renew_info;

    public static final class Builder extends Message.Builder<NobleConf, Builder> {
        private int _noble_type_value;
        public PriceConf buy_info;
        public List<NobleIcon> icons;
        public String noble_icon;
        public String noble_name;
        public NobleType noble_type;
        public PriceConf renew_info;

        public Builder() {
            this.icons = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._noble_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NobleConf build() {
            return new NobleConf(this.noble_type, this._noble_type_value, this.buy_info, this.renew_info, this.noble_icon, this.noble_name, this.icons, super.buildUnknownFields());
        }

        public Builder buy_info(PriceConf r1) {
            this.buy_info = r1;
            return this;
        }

        public Builder icons(List<NobleIcon> r1) {
            Internal.checkElementsNotNull(r1);
            this.icons = r1;
            return this;
        }

        public Builder noble_icon(String r1) {
            this.noble_icon = r1;
            return this;
        }

        public Builder noble_name(String r1) {
            this.noble_name = r1;
            return this;
        }

        public Builder noble_type(NobleType r2) {
            this.noble_type = r2;
            if (r2 == NobleType.UNRECOGNIZED) goto L5;
            this._noble_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder renew_info(PriceConf r1) {
            this.renew_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NobleConf> r0 = ProtoAdapter.newMessageAdapter(NobleConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NOBLE_TYPE = NobleType.NobleTypeNone;
    }

    public NobleConf(NobleType r10, int r11, PriceConf r12, PriceConf r13, String r14, String r15, List<NobleIcon> r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public NobleConf(NobleType r2, int r3, PriceConf r4, PriceConf r5, String r6, String r7, List<NobleIcon> r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_NOBLE_TYPE.getValue();
        this.noble_type = r2;
        this._noble_type_value = r3;
        this.buy_info = r4;
        this.renew_info = r5;
        this.noble_icon = r6;
        this.noble_name = r7;
        this.icons = Internal.immutableCopyOf("icons", r8);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NobleConf) == true) goto L8;
        return false;
    L8:
        NobleConf r6 = (NobleConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.noble_type, r6.noble_type) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._noble_type_value), Integer.valueOf(r6._noble_type_value)) == false) goto L25;
        if (Internal.equals(this.buy_info, r6.buy_info) == false) goto L25;
        if (Internal.equals(this.renew_info, r6.renew_info) == false) goto L25;
        if (Internal.equals(this.noble_icon, r6.noble_icon) == false) goto L25;
        if (Internal.equals(this.noble_name, r6.noble_name) == false) goto L25;
        if (this.icons.equals(r6.icons) == false) goto L25;
        return true;
    }

    public final int getNoble_typeValue() {
        return this._noble_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        NobleType r2 = this.noble_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._noble_type_value) * 37;
        PriceConf r6 = this.buy_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        PriceConf r9 = this.renew_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.noble_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.noble_name;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.icons.hashCode();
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
        r0.noble_type = this.noble_type;
        Builder.access$002(r0, this._noble_type_value);
        r0.buy_info = this.buy_info;
        r0.renew_info = this.renew_info;
        r0.noble_icon = this.noble_icon;
        r0.noble_name = this.noble_name;
        r0.icons = Internal.copyOf(this.icons);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
