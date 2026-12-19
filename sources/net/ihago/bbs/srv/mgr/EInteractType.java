package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EInteractType extends Enum<EInteractType> implements WireEnum {
    private static final /* synthetic */ EInteractType[] $VALUES = null;
    public static final ProtoAdapter<EInteractType> ADAPTER = null;
    public static final EInteractType Comment = null;
    public static final EInteractType Like = null;
    public static final EInteractType Post = null;
    public static final EInteractType UNRECOGNIZED = null;
    public static final EInteractType View = null;
    private final int value;

    static {
        EInteractType r0 = new EInteractType("Post", 0, 0);
        Post = r0;
        EInteractType r1 = new EInteractType("Comment", 1, 1);
        Comment = r1;
        EInteractType r3 = new EInteractType("Like", 2, 2);
        Like = r3;
        EInteractType r5 = new EInteractType("View", 3, 3);
        View = r5;
        EInteractType r7 = new EInteractType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EInteractType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EInteractType.class);
    }

    private EInteractType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EInteractType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return View;
    L14:
        return Like;
    L16:
        return Comment;
    L18:
        return Post;
    }

    public static EInteractType valueOf(String r1) {
        return (EInteractType) Enum.valueOf(EInteractType.class, r1);
    }

    public static EInteractType[] values() {
        return (EInteractType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
