package kmm.com.hummer.im.model.chat.roaming;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final enum ChatListReplyType extends Enum<ChatListReplyType> {
    private static final /* synthetic */ ChatListReplyType[] $VALUES = null;
    public static final ChatListReplyType Active = null;
    public static final ChatListReplyType All = null;
    public static final ChatListReplyType Request = null;
    public static final ChatListReplyType UnActive = null;
    public static final ChatListReplyType Unreplied = null;
    private final int value;

    private static final /* synthetic */ ChatListReplyType[] $values() {
        return new ChatListReplyType[]{All, Request, Unreplied, Active, UnActive};
    }

    static {
        All = new ChatListReplyType("All", 0, 0);
        Request = new ChatListReplyType("Request", 1, 1);
        Unreplied = new ChatListReplyType("Unreplied", 2, 2);
        Active = new ChatListReplyType("Active", 3, 3);
        UnActive = new ChatListReplyType("UnActive", 4, 4);
        $VALUES = $values();
    }

    private ChatListReplyType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChatListReplyType valueOf(String r1) {
        return (ChatListReplyType) Enum.valueOf(ChatListReplyType.class, r1);
    }

    public static ChatListReplyType[] values() {
        return (ChatListReplyType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
