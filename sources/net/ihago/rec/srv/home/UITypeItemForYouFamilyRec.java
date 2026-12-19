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
public final class UITypeItemForYouFamilyRec extends AndroidMessage<UITypeItemForYouFamilyRec, Builder> {
    public static final ProtoAdapter<UITypeItemForYouFamilyRec> ADAPTER = null;
    public static final Parcelable.Creator<UITypeItemForYouFamilyRec> CREATOR = null;
    public static final String DEFAULT_FAMILYID = "";
    public static final String DEFAULT_PLAYBTN = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String familyId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String playbtn;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> usersAvatars;

    public static final class Builder extends Message.Builder<UITypeItemForYouFamilyRec, Builder> {
        public String familyId;
        public String playbtn;
        public String title;
        public List<String> usersAvatars;

        public Builder() {
            this.usersAvatars = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UITypeItemForYouFamilyRec build() {
            return new UITypeItemForYouFamilyRec(this.familyId, this.usersAvatars, this.title, this.playbtn, super.buildUnknownFields());
        }

        public Builder familyId(String r1) {
            this.familyId = r1;
            return this;
        }

        public Builder playbtn(String r1) {
            this.playbtn = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder usersAvatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.usersAvatars = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UITypeItemForYouFamilyRec> r0 = ProtoAdapter.newMessageAdapter(UITypeItemForYouFamilyRec.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UITypeItemForYouFamilyRec(String r7, List<String> r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public UITypeItemForYouFamilyRec(String r2, List<String> r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.familyId = r2;
        this.usersAvatars = Internal.immutableCopyOf("usersAvatars", r3);
        this.title = r4;
        this.playbtn = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UITypeItemForYouFamilyRec) == true) goto L8;
        return false;
    L8:
        UITypeItemForYouFamilyRec r6 = (UITypeItemForYouFamilyRec) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.familyId, r6.familyId) == false) goto L19;
        if (this.usersAvatars.equals(r6.usersAvatars) == false) goto L19;
        if (Internal.equals(this.title, r6.title) == false) goto L19;
        if (Internal.equals(this.playbtn, r6.playbtn) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.familyId;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.usersAvatars.hashCode()) * 37;
        String r6 = this.title;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.playbtn;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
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
        r0.familyId = this.familyId;
        r0.usersAvatars = Internal.copyOf(this.usersAvatars);
        r0.title = this.title;
        r0.playbtn = this.playbtn;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
