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
public final class UITypeItemDataGameWithUserAvatar extends AndroidMessage<UITypeItemDataGameWithUserAvatar, Builder> {
    public static final ProtoAdapter<UITypeItemDataGameWithUserAvatar> ADAPTER = null;
    public static final Parcelable.Creator<UITypeItemDataGameWithUserAvatar> CREATOR = null;
    public static final String DEFAULT_DESC = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> playerAvatars;

    public static final class Builder extends Message.Builder<UITypeItemDataGameWithUserAvatar, Builder> {
        public String desc;
        public List<String> playerAvatars;

        public Builder() {
            this.playerAvatars = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UITypeItemDataGameWithUserAvatar build() {
            return new UITypeItemDataGameWithUserAvatar(this.playerAvatars, this.desc, super.buildUnknownFields());
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder playerAvatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.playerAvatars = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UITypeItemDataGameWithUserAvatar> r0 = ProtoAdapter.newMessageAdapter(UITypeItemDataGameWithUserAvatar.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UITypeItemDataGameWithUserAvatar(List<String> r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UITypeItemDataGameWithUserAvatar(List<String> r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.playerAvatars = Internal.immutableCopyOf("playerAvatars", r2);
        this.desc = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UITypeItemDataGameWithUserAvatar) == true) goto L8;
        return false;
    L8:
        UITypeItemDataGameWithUserAvatar r6 = (UITypeItemDataGameWithUserAvatar) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.playerAvatars.equals(r6.playerAvatars) == false) goto L15;
        if (Internal.equals(this.desc, r6.desc) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.playerAvatars.hashCode()) * 37;
        String r2 = this.desc;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.playerAvatars = Internal.copyOf(this.playerAvatars);
        r0.desc = this.desc;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
