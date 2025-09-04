package MyProject.mySpringProject.domain;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Repository
public class ItemRepository {

    private final static HashMap<Long, Item> store = new HashMap<>();
    private static Long sequence = 0L;

    // 회원 저장
    public Item save(Item item){
        item.setId(++sequence);
        store.put(item.getId(), item);
        return item;
    }

    // 회원 아이디로 아이템 조회
    public Item findById(Long id){
        return store.get(id);
    }

    // 회원 리스트
    public List<Item> findAll(){
        return new ArrayList<>(store.values());
    }

    // 회원 수정
    public void update(Long itemId, Item updateParam){
        Item findItem = findById(itemId);
        findItem.setItemName(updateParam.getItemName());
        findItem.setPrice(updateParam.getPrice());
        findItem.setQuantity(updateParam.getQuantity());
    }

    // store clear
    public void clear(){
        store.clear();
    }
}
