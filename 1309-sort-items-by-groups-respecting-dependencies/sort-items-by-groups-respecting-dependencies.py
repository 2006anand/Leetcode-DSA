from collections import defaultdict, deque

class Solution:
    def sortItems(self, n, m, group, beforeItems):
        for i in range(n):
            if group[i] == -1:
                group[i] = m
                m += 1

        group_graph = defaultdict(list)
        item_graph = defaultdict(list)

        group_indegree = [0] * m
        item_indegree = [0] * n

        for i in range(n):
            for prev in beforeItems[i]:
                item_graph[prev].append(i)
                item_indegree[i] += 1

                if group[prev] != group[i]:
                    group_graph[group[prev]].append(group[i])
                    group_indegree[group[i]] += 1

        def topo_sort(graph, indegree, size):
            q = deque(i for i in range(size) if indegree[i] == 0)
            order = []

            while q:
                node = q.popleft()
                order.append(node)

                for nei in graph[node]:
                    indegree[nei] -= 1
                    if indegree[nei] == 0:
                        q.append(nei)

            return order if len(order) == size else []

        group_order = topo_sort(group_graph, group_indegree, m)

        if not group_order:
            return []

        item_order = topo_sort(item_graph, item_indegree, n)

        if not item_order:
            return []

        group_items = defaultdict(list)

        for item in item_order:
            group_items[group[item]].append(item)

        ans = []

        for g in group_order:
            ans.extend(group_items[g])

        return ans