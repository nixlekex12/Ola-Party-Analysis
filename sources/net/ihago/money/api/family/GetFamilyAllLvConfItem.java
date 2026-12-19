package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyAllLvConfItem extends AndroidMessage<GetFamilyAllLvConfItem, Builder> {
    public static final ProtoAdapter<GetFamilyAllLvConfItem> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyAllLvConfItem> CREATOR = null;
    public static final String DEFAULT_APP = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String app;

    @WireField(adapter = "net.ihago.money.api.family.GetFamilyAllLvConfItem$FamilyLvConfAreaItem#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<FamilyLvConfAreaItem> item;

    public static final class Builder extends Message.Builder<GetFamilyAllLvConfItem, Builder> {
        public String app;
        public List<FamilyLvConfAreaItem> item;

        public Builder() {
            this.item = Internal.newMutableList();
        }

        public Builder app(String r1) {
            this.app = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyAllLvConfItem build() {
            return new GetFamilyAllLvConfItem(this.app, this.item, super.buildUnknownFields());
        }

        public Builder item(List<FamilyLvConfAreaItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.item = r1;
            return this;
        }
    }

    public static final class FamilyLvConfAreaItem extends AndroidMessage<FamilyLvConfAreaItem, Builder> {
        public static final ProtoAdapter<FamilyLvConfAreaItem> ADAPTER = null;
        public static final Parcelable.Creator<FamilyLvConfAreaItem> CREATOR = null;
        public static final String DEFAULT_AREA = "";
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String area;

        @WireField(adapter = "net.ihago.money.api.family.FamilyLvConf#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
        public final List<FamilyLvConf> family_lv_cnf;

        @WireField(adapter = "net.ihago.money.api.family.MemberLvConf#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
        public final List<MemberLvConf> member_lv_cnf;

        public static final class Builder extends Message.Builder<FamilyLvConfAreaItem, Builder> {
            public String area;
            public List<FamilyLvConf> family_lv_cnf;
            public List<MemberLvConf> member_lv_cnf;

            public Builder() {
                this.family_lv_cnf = Internal.newMutableList();
                this.member_lv_cnf = Internal.newMutableList();
            }

            public Builder area(String r1) {
                this.area = r1;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public FamilyLvConfAreaItem build() {
                return new FamilyLvConfAreaItem(this.area, this.family_lv_cnf, this.member_lv_cnf, super.buildUnknownFields());
            }

            public Builder family_lv_cnf(List<FamilyLvConf> r1) {
                Internal.checkElementsNotNull(r1);
                this.family_lv_cnf = r1;
                return this;
            }

            public Builder member_lv_cnf(List<MemberLvConf> r1) {
                Internal.checkElementsNotNull(r1);
                this.member_lv_cnf = r1;
                return this;
            }
        }

        static {
            ProtoAdapter<FamilyLvConfAreaItem> r0 = ProtoAdapter.newMessageAdapter(FamilyLvConfAreaItem.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
        }

        public FamilyLvConfAreaItem(String r2, List<FamilyLvConf> r3, List<MemberLvConf> r4) {
            this(r2, r3, r4, ByteString.EMPTY);
        }

        public FamilyLvConfAreaItem(String r2, List<FamilyLvConf> r3, List<MemberLvConf> r4, ByteString r5) {
            super(ADAPTER, r5);
            this.area = r2;
            this.family_lv_cnf = Internal.immutableCopyOf("family_lv_cnf", r3);
            this.member_lv_cnf = Internal.immutableCopyOf("member_lv_cnf", r4);
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof FamilyLvConfAreaItem) == true) goto L8;
            return false;
        L8:
            FamilyLvConfAreaItem r6 = (FamilyLvConfAreaItem) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L17:
            return false;
        L11:
            if (Internal.equals(this.area, r6.area) == false) goto L17;
            if (this.family_lv_cnf.equals(r6.family_lv_cnf) == false) goto L17;
            if (this.member_lv_cnf.equals(r6.member_lv_cnf) == false) goto L17;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L10;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.area;
            if (r2 == null) goto L7;
            int r3 = r2.hashCode();
        L8:
            int r4 = ((((r1 + r3) * 37) + this.family_lv_cnf.hashCode()) * 37) + this.member_lv_cnf.hashCode();
            this.hashCode = r4;
            return r4;
        L7:
            r3 = 0;
            goto L8
        L10:
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.area = this.area;
            r0.family_lv_cnf = Internal.copyOf(this.family_lv_cnf);
            r0.member_lv_cnf = Internal.copyOf(this.member_lv_cnf);
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<GetFamilyAllLvConfItem> r0 = ProtoAdapter.newMessageAdapter(GetFamilyAllLvConfItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFamilyAllLvConfItem(String r2, List<FamilyLvConfAreaItem> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetFamilyAllLvConfItem(String r2, List<FamilyLvConfAreaItem> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.app = r2;
        this.item = Internal.immutableCopyOf("item", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyAllLvConfItem) == true) goto L8;
        return false;
    L8:
        GetFamilyAllLvConfItem r6 = (GetFamilyAllLvConfItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.app, r6.app) == false) goto L15;
        if (this.item.equals(r6.item) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.app;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.item.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.app = this.app;
        r0.item = Internal.copyOf(this.item);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
