package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UITypeItemTodayChannelClassifyEnt extends AndroidMessage<UITypeItemTodayChannelClassifyEnt, Builder> {
    public static final ProtoAdapter<UITypeItemTodayChannelClassifyEnt> ADAPTER = null;
    public static final Parcelable.Creator<UITypeItemTodayChannelClassifyEnt> CREATOR = null;
    public static final String DEFAULT_BACKGROUNDIMG = "";
    public static final Integer DEFAULT_CATID = null;
    public static final Boolean DEFAULT_ISGAME = null;
    public static final String DEFAULT_TAGICON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String backgroundImg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer catId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean isGame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tagIcon;

    public static final class Builder extends Message.Builder<UITypeItemTodayChannelClassifyEnt, Builder> {
        public String backgroundImg;
        public int catId;
        public boolean isGame;
        public String tagIcon;

        public Builder() {
        }

        public Builder backgroundImg(String r1) {
            this.backgroundImg = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UITypeItemTodayChannelClassifyEnt build() {
            return new UITypeItemTodayChannelClassifyEnt(this.tagIcon, Integer.valueOf(this.catId), Boolean.valueOf(this.isGame), this.backgroundImg, super.buildUnknownFields());
        }

        public Builder catId(Integer r1) {
            this.catId = r1.intValue();
            return this;
        }

        public Builder isGame(Boolean r1) {
            this.isGame = r1.booleanValue();
            return this;
        }

        public Builder tagIcon(String r1) {
            this.tagIcon = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UITypeItemTodayChannelClassifyEnt> r0 = ProtoAdapter.newMessageAdapter(UITypeItemTodayChannelClassifyEnt.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CATID = 0;
        DEFAULT_ISGAME = Boolean.FALSE;
    }

    public UITypeItemTodayChannelClassifyEnt(String r7, Integer r8, Boolean r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public UITypeItemTodayChannelClassifyEnt(String r2, Integer r3, Boolean r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.tagIcon = r2;
        this.catId = r3;
        this.isGame = r4;
        this.backgroundImg = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UITypeItemTodayChannelClassifyEnt) == true) goto L8;
        return false;
    L8:
        UITypeItemTodayChannelClassifyEnt r6 = (UITypeItemTodayChannelClassifyEnt) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.tagIcon, r6.tagIcon) == false) goto L19;
        if (Internal.equals(this.catId, r6.catId) == false) goto L19;
        if (Internal.equals(this.isGame, r6.isGame) == false) goto L19;
        if (Internal.equals(this.backgroundImg, r6.backgroundImg) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.tagIcon;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.catId;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.isGame;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.backgroundImg;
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
        r0.tagIcon = this.tagIcon;
        r0.catId = this.catId.intValue();
        r0.isGame = this.isGame.booleanValue();
        r0.backgroundImg = this.backgroundImg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
