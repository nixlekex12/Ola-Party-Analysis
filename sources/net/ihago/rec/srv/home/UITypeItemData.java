package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UITypeItemData extends AndroidMessage<UITypeItemData, Builder> {
    public static final ProtoAdapter<UITypeItemData> ADAPTER = null;
    public static final Parcelable.Creator<UITypeItemData> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.UITypeItemTodayChannelClassifyEnt#ADAPTER", tag = 3)
    public final UITypeItemTodayChannelClassifyEnt iITypeItemTodayChannelClassifyEnt;

    @WireField(adapter = "net.ihago.rec.srv.home.UITypeItemDataGameWithUserAvatar#ADAPTER", tag = 1)
    public final UITypeItemDataGameWithUserAvatar uITypeItemDataGameWithUserAvatar;

    @WireField(adapter = "net.ihago.rec.srv.home.UITypeItemForYouFamilyRec#ADAPTER", tag = 5)
    public final UITypeItemForYouFamilyRec uITypeItemForYouFamilyRec;

    @WireField(adapter = "net.ihago.rec.srv.home.UITypeItemQuickJoinEnt#ADAPTER", tag = 4)
    public final UITypeItemQuickJoinEnt uITypeItemQuickJoinEnt;

    @WireField(adapter = "net.ihago.rec.srv.home.UITypeItemTodayForYouRecnxn#ADAPTER", tag = 2)
    public final UITypeItemTodayForYouRecnxn uITypeItemTodayForYouRecnxn;

    public static final class Builder extends Message.Builder<UITypeItemData, Builder> {
        public UITypeItemTodayChannelClassifyEnt iITypeItemTodayChannelClassifyEnt;
        public UITypeItemDataGameWithUserAvatar uITypeItemDataGameWithUserAvatar;
        public UITypeItemForYouFamilyRec uITypeItemForYouFamilyRec;
        public UITypeItemQuickJoinEnt uITypeItemQuickJoinEnt;
        public UITypeItemTodayForYouRecnxn uITypeItemTodayForYouRecnxn;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UITypeItemData build() {
            return new UITypeItemData(this.uITypeItemDataGameWithUserAvatar, this.uITypeItemTodayForYouRecnxn, this.iITypeItemTodayChannelClassifyEnt, this.uITypeItemQuickJoinEnt, this.uITypeItemForYouFamilyRec, super.buildUnknownFields());
        }

        public Builder iITypeItemTodayChannelClassifyEnt(UITypeItemTodayChannelClassifyEnt r1) {
            this.iITypeItemTodayChannelClassifyEnt = r1;
            return this;
        }

        public Builder uITypeItemDataGameWithUserAvatar(UITypeItemDataGameWithUserAvatar r1) {
            this.uITypeItemDataGameWithUserAvatar = r1;
            return this;
        }

        public Builder uITypeItemForYouFamilyRec(UITypeItemForYouFamilyRec r1) {
            this.uITypeItemForYouFamilyRec = r1;
            return this;
        }

        public Builder uITypeItemQuickJoinEnt(UITypeItemQuickJoinEnt r1) {
            this.uITypeItemQuickJoinEnt = r1;
            return this;
        }

        public Builder uITypeItemTodayForYouRecnxn(UITypeItemTodayForYouRecnxn r1) {
            this.uITypeItemTodayForYouRecnxn = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UITypeItemData> r0 = ProtoAdapter.newMessageAdapter(UITypeItemData.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UITypeItemData(UITypeItemDataGameWithUserAvatar r8, UITypeItemTodayForYouRecnxn r9, UITypeItemTodayChannelClassifyEnt r10, UITypeItemQuickJoinEnt r11, UITypeItemForYouFamilyRec r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public UITypeItemData(UITypeItemDataGameWithUserAvatar r2, UITypeItemTodayForYouRecnxn r3, UITypeItemTodayChannelClassifyEnt r4, UITypeItemQuickJoinEnt r5, UITypeItemForYouFamilyRec r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uITypeItemDataGameWithUserAvatar = r2;
        this.uITypeItemTodayForYouRecnxn = r3;
        this.iITypeItemTodayChannelClassifyEnt = r4;
        this.uITypeItemQuickJoinEnt = r5;
        this.uITypeItemForYouFamilyRec = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UITypeItemData) == true) goto L8;
        return false;
    L8:
        UITypeItemData r6 = (UITypeItemData) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uITypeItemDataGameWithUserAvatar, r6.uITypeItemDataGameWithUserAvatar) == false) goto L21;
        if (Internal.equals(this.uITypeItemTodayForYouRecnxn, r6.uITypeItemTodayForYouRecnxn) == false) goto L21;
        if (Internal.equals(this.iITypeItemTodayChannelClassifyEnt, r6.iITypeItemTodayChannelClassifyEnt) == false) goto L21;
        if (Internal.equals(this.uITypeItemQuickJoinEnt, r6.uITypeItemQuickJoinEnt) == false) goto L21;
        if (Internal.equals(this.uITypeItemForYouFamilyRec, r6.uITypeItemForYouFamilyRec) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        UITypeItemDataGameWithUserAvatar r2 = this.uITypeItemDataGameWithUserAvatar;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UITypeItemTodayForYouRecnxn r6 = this.uITypeItemTodayForYouRecnxn;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        UITypeItemTodayChannelClassifyEnt r9 = this.iITypeItemTodayChannelClassifyEnt;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        UITypeItemQuickJoinEnt r12 = this.uITypeItemQuickJoinEnt;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        UITypeItemForYouFamilyRec r15 = this.uITypeItemForYouFamilyRec;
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
        r0.uITypeItemDataGameWithUserAvatar = this.uITypeItemDataGameWithUserAvatar;
        r0.uITypeItemTodayForYouRecnxn = this.uITypeItemTodayForYouRecnxn;
        r0.iITypeItemTodayChannelClassifyEnt = this.iITypeItemTodayChannelClassifyEnt;
        r0.uITypeItemQuickJoinEnt = this.uITypeItemQuickJoinEnt;
        r0.uITypeItemForYouFamilyRec = this.uITypeItemForYouFamilyRec;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
