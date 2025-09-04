package MyProject.mySpringProject.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;


class ItemRepositoryTest {
    ItemRepository itemRepository = new ItemRepository();

    @AfterEach
    void afterEach(){
        itemRepository.clear();;
    }

    @Test
    void save() {
        // given
        Item itemA = new Item("Item A", 10000, 10);

        // when
        Item savedItem = itemRepository.save(itemA);

        // then
        String itemName = itemA.getItemName();
        assertThat(savedItem.getItemName()).isEqualTo(itemName);
    }

    @Test
    void findById() {
        // given
        Item itemA = new Item("Item A", 10000, 10);

        // when
        Item savedItem = itemRepository.save(itemA);

        // then
        assertThat(savedItem.getId()).isEqualTo(1);
    }

    @Test
    void findAll() {
        // given
        Item itemA = new Item("ItemA", 10000, 10);
        Item itemB = new Item("ItemB", 20000, 20);
        itemRepository.save(itemA);
        itemRepository.save(itemB);

        // when
        List<Item> items = itemRepository.findAll();

        // then
        assertThat(items.size()).isEqualTo(2);
    }

    @Test
    void update() {
        // given
        Item itemA = new Item("ItemA", 10000, 10);
        Item savedItem = itemRepository.save(itemA);
        Long id = savedItem.getId();

        // when
        Item itemB = new Item("ItemB", 20000, 20);
        itemRepository.update(id, itemB);

        Item updatedId = itemRepository.findById(id);

        // then
        assertThat(updatedId.getItemName()).isEqualTo(itemB.getItemName());
        assertThat(updatedId.getPrice()).isEqualTo(20000);
        assertThat(updatedId.getQuantity()).isEqualTo(20);
    }
}