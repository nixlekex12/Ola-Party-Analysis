package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UITypeItemTodayForYouRecnxn extends AndroidMessage<UITypeItemTodayForYouRecnxn, Builder> {
    public static final ProtoAdapter<UITypeItemTodayForYouRecnxn> ADAPTER = null;
    public static final Parcelable.Creator<UITypeItemTodayForYouRecnxn> CREATOR = null;
    public static final String DEFAULT_DESC = "";
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_ITEMCOVER = "";
    public static final String DEFAULT_ITEMCOVERGIF = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String itemCover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String itemCoverGif;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> userAvatars;

    public static final class Builder extends Message.Builder<UITypeItemTodayForYouRecnxn, Builder> {
        public String desc;
        public String icon;
        public String itemCover;
        public String itemCoverGif;
        public List<String> userAvatars;

        public Builder() {
            this.userAvatars = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UITypeItemTodayForYouRecnxn build() {
            return new UITypeItemTodayForYouRecnxn(this.userAvatars, this.desc, this.icon, this.itemCover, this.itemCoverGif, super.buildUnknownFields());
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder itemCover(String r1) {
            this.itemCover = r1;
            return this;
        }

        public Builder itemCoverGif(String r1) {
            this.itemCoverGif = r1;
            return this;
        }

        public Builder userAvatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.userAvatars = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UITypeItemTodayForYouRecnxn> r0 = ProtoAdapter.newMessageAdapter(UITypeItemTodayForYouRecnxn.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UITypeItemTodayForYouRecnxn(List<String> r8, String r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public UITypeItemTodayForYouRecnxn(List<String> r2, String r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.userAvatars = Internal.immutableCopyOf("userAvatars", r2);
        this.desc = r3;
        this.icon = r4;
        this.itemCover = r5;
        this.itemCoverGif = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UITypeItemTodayForYouRecnxn) == true) goto L8;
        return false;
    L8:
        UITypeItemTodayForYouRecnxn r6 = (UITypeItemTodayForYouRecnxn) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (this.userAvatars.equals(r6.userAvatars) == false) goto L21;
        if (Internal.equals(this.desc, r6.desc) == false) goto L21;
        if (Internal.equals(this.icon, r6.icon) == false) goto L21;
        if (Internal.equals(this.itemCover, r6.itemCover) == false) goto L21;
        if (Internal.equals(this.itemCoverGif, r6.itemCoverGif) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = ((unknownFields().hashCode() * 37) + this.userAvatars.hashCode()) * 37;
        String r2 = this.desc;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.itemCover;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.itemCoverGif;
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
        r0.userAvatars = Internal.copyOf(this.userAvatars);
        r0.desc = this.desc;
        r0.icon = this.icon;
        r0.itemCover = this.itemCover;
        r0.itemCoverGif = this.itemCoverGif;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
