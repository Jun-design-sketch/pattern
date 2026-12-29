import { useState } from "react";

export type User = {
    id: number;
    name: string;
};

export type UserFetcher = (id: number) => Promise<User>;

// {
//     user: User | null;
//     loading: boolean;
//     load: (id: number) => Promise<void>;
// }
export function useUser(fetcher: UserFetcher) {
    const [user, setUser] = useState<User | null>(null);
    const [loading, setLoading] = useState(false);
    async function load(id: number) {
        try {
            setLoading(true);
            // データ取得方法と状態管理の責務を分離
            const result = await fetcher(id);
            setUser(result);
        } finally {
            setLoading(false);
        }
    }
    return {user, loading, load};
}